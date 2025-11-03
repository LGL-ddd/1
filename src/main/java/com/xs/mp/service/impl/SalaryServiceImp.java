package com.xs.mp.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xs.mp.domain.dto.SalaryInputDTO;
import com.xs.mp.domain.po.Employee;
import com.xs.mp.domain.po.InsuranceSetting;
import com.xs.mp.domain.po.Salary;
import com.xs.mp.domain.po.TaxRate;
import com.xs.mp.mapper.EmployeeMapper;
import com.xs.mp.mapper.InsuranceSettingMapper;
import com.xs.mp.mapper.SalaryMapper;
import com.xs.mp.mapper.TaxRateMapper;
import com.xs.mp.service.SalaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SalaryServiceImp extends ServiceImpl<SalaryMapper,Salary> implements SalaryService {

    private final EmployeeMapper employeeMapper;
    private final InsuranceSettingMapper insuranceSettingMapper;
    private final TaxRateMapper taxRateMapper;
    private final SalaryMapper salaryMapper;

    /**
     * 根据输入表单计算工资明细，并保存到数据库
     */

    @Override
    public void calculateAndSaveSalary(SalaryInputDTO dto) {
        // 1. 查询员工信息
        Employee employee = employeeMapper.selectById(dto.getEmployeeId());
        if (employee == null) {
            throw new IllegalArgumentException("员工不存在");
        }

        // 2. 准备各项工资数据
        BigDecimal baseSalary = employee.getBaseSalary(); // 基本工资来源于员工表
        BigDecimal bonus = Optional.ofNullable(dto.getBonus()).orElse(BigDecimal.ZERO); // 奖金
        BigDecimal allowance = Optional.ofNullable(dto.getAllowance()).orElse(BigDecimal.ZERO); // 补贴
        BigDecimal deductions = Optional.ofNullable(dto.getDeductions()).orElse(BigDecimal.ZERO);

        // 3. 计算社保（根据社保配置和工资基数）
        BigDecimal insurance = calculateInsurance(baseSalary);

        // 4. 计算应纳税所得额 = 工资总额 - 社保 - 起征点(5000元) - 扣款
        BigDecimal taxableIncome = baseSalary.add(bonus).add(allowance).subtract(insurance).subtract(BigDecimal.valueOf(5000)).subtract(deductions);
        if (taxableIncome.compareTo(BigDecimal.ZERO) < 0) {
            taxableIncome = BigDecimal.ZERO;
        }

        // 5. 根据个税速算扣除表计算个税金额
        BigDecimal tax = calculateTax(taxableIncome);

        // 6. 计算实发工资 = 基本工资 + 奖金 + 补贴 - 社保 - 个税
        BigDecimal netSalary = baseSalary.add(bonus).add(allowance).subtract(insurance).subtract(tax);

        // 7. 封装并保存工资信息
        Salary salary = new Salary();
        salary.setEmployeeId(dto.getEmployeeId());
        salary.setYearMonth(dto.getYearMonth());
        salary.setBaseSalary(baseSalary);
        salary.setBonus(bonus);
        salary.setAllowance(allowance);
        salary.setInsurance(insurance);
        salary.setTax(tax);
        salary.setNetSalary(netSalary);
        salary.setDeductions(deductions);
        salary.setDeductionRemark(dto.getDeductionRemark());
        salary.setGrossSalary(netSalary.add(tax).subtract(deductions));

        // 插入工资表
        salaryMapper.insert(salary);
    }

    /**
     * 计算员工个人应缴社保金额（遍历所有社保类型）
     */
    @Override
    public BigDecimal calculateInsurance(BigDecimal baseSalary) {
        List<InsuranceSetting> list = insuranceSettingMapper.selectList(null);
        BigDecimal total = BigDecimal.ZERO;

        for (InsuranceSetting item : list) {
            BigDecimal base = baseSalary;

            // 限定社保缴纳基数在 minBase ~ maxBase 区间
            if (item.getMinBase() != null && base.compareTo(item.getMinBase()) < 0) {
                base = item.getMinBase();
            }
            if (item.getMaxBase() != null && base.compareTo(item.getMaxBase()) > 0) {
                base = item.getMaxBase();
            }

            // 计算该项社保的个人缴纳金额
            BigDecimal personal = base.multiply(item.getPersonalRate().divide(BigDecimal.valueOf(100)));
            total = total.add(personal); // 累加总社保
        }

        return total.setScale(2, RoundingMode.HALF_UP); // 保留两位小数
    }

    /**
     * 根据个税速算扣除法计算应缴个税
     */
    @Override
    public BigDecimal calculateTax(BigDecimal taxableIncome) {
        List<TaxRate> rates = taxRateMapper.selectList(null);

        for (TaxRate rate : rates) {
            boolean match = taxableIncome.compareTo(rate.getMinIncome()) >= 0 &&
                    (rate.getMaxIncome() == null || taxableIncome.compareTo(rate.getMaxIncome()) <= 0);
            if (match) {
                // 应纳税额 * 税率 - 速算扣除数，结果不得为负
                return taxableIncome
                        .multiply(rate.getRate().divide(BigDecimal.valueOf(100))) // 税率为百分数
                        .subtract(rate.getQuickDeduction()) // 扣除速算扣除数
                        .max(BigDecimal.ZERO) // 不能小于 0
                        .setScale(2, RoundingMode.HALF_UP);
            }
        }

        return BigDecimal.ZERO; // 没有匹配税率时默认个税为0
    }
}
