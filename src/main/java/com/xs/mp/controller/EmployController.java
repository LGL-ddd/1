package com.xs.mp.controller;
import com.xs.mp.domain.dto.SalaryManagementDTO;
import com.xs.mp.domain.po.SalaryManagement;
import com.xs.mp.service.EmployeeReService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;



import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.List;
import java.math.RoundingMode;

@RestController
@RequestMapping("/demo")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "员工工资管理")
public class EmployController {

    @Qualifier("employeeReService")
    private final EmployeeReService salaryService;


//    页面展示
    @GetMapping("/find_all")
    public Map<String,Object> getAllEmployees() {
        try{
            List<SalaryManagement> employees = salaryService.findAll();
            Map<String, Object> response = new HashMap<>();
            response.put("code", 200);
            response.put("data", employees);
            response.put("message", "查询成功");
            return response;
        }
        catch (Exception e){
            Map<String, Object> response = new HashMap<>();
            response.put("code", 500);
            response.put("message", "查询失败: " + e.getMessage());
            return response;
        }
//
    }

    // 添加员工工资信息 - POST请求
    @PostMapping("/add")
    public Map<String, Object> addEmployee(@RequestBody SalaryManagement employee) {
        Map<String, Object> response = new HashMap<>();
        try {
            // 检查员工是否已存在
            SalaryManagement existingEmployee = salaryService.findByEmployeeId(employee.getEmployeeId());
            if (existingEmployee != null) {
                response.put("code", 400);
                response.put("message", "员工工号已存在");
                return response;
            }

            // 计算应发工资（税前总额）
            BigDecimal grossSalary = calculateGrossSalary(employee);
            // 计算应纳税所得额
            BigDecimal taxableIncome = calculateTaxableIncome(grossSalary);
            // 计算个人所得税
            BigDecimal incomeTax = calculateIncomeTax(taxableIncome);
            // 计算实发工资（税后工资）
            BigDecimal netSalary = grossSalary.subtract(incomeTax);
            // 设置计算后的字段
            employee.setGrossSalary(grossSalary.setScale(2, RoundingMode.HALF_UP));
            employee.setIncomeTax(incomeTax.setScale(2, RoundingMode.HALF_UP));
            employee.setNetSalary(netSalary.setScale(2, RoundingMode.HALF_UP));

            // 设置创建和更新时间
            LocalDateTime now = LocalDateTime.now();
            employee.setPaymentDate(LocalDate.from(now));
            employee.setCreatedAt(now);
            employee.setUpdatedAt(now);

            // 保存到数据库
            boolean result = salaryService.insert(employee);
            if (result) {
                response.put("code", 200);
                response.put("message", "员工工资信息添加成功");
                response.put("data", employee);
                response.put("generatedId", employee.getId()); // MyBatis-Plus 会自动回填ID
                log.info("员工添加成功，ID: {}", employee.getId());
            } else {
                response.put("code", 500);
                response.put("message", "添加失败");
                log.error("员工添加失败");
            }
            return response;

        } catch (Exception e) {
            response.put("code", 500);
            response.put("message", "添加失败: " + e.getMessage());
            return response;
        }
    }

    private BigDecimal calculateGrossSalary(SalaryManagement employee) {
        BigDecimal baseSalary = employee.getBaseSalary();
        BigDecimal performanceSalary = employee.getPerformanceSalary();
        BigDecimal communicationAllowance = employee.getCommunicationAllowance();
        BigDecimal housingFund = employee.getHousingFund();
        BigDecimal mealAllowance = employee.getMealAllowance();
        BigDecimal transportationAllowance = employee.getTransportationAllowance();
        BigDecimal socialSecurity = employee.getSocialSecurity();
        BigDecimal deductionAmount = employee.getDeductionAmount();

        return baseSalary.add(performanceSalary)
                .add(communicationAllowance)
                .add(housingFund)
                .add(mealAllowance)
                .add(transportationAllowance)
                .subtract(socialSecurity)
                .subtract(deductionAmount);
    }

//
//    // 税费计算函数
    private BigDecimal calculateTaxableIncome(BigDecimal grossSalary) {
        BigDecimal threshold = new BigDecimal("5000");
        BigDecimal taxable = grossSalary.subtract(threshold);
        return taxable.compareTo(BigDecimal.ZERO) > 0 ? taxable : BigDecimal.ZERO;
    }

    private BigDecimal calculateIncomeTax(BigDecimal grossSalary) {
        BigDecimal taxableIncome = calculateTaxableIncome(grossSalary);

        if (taxableIncome.compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO;
        }
//
//        // 税率表
     TaxBracket[] taxBrackets = {
                new TaxBracket(new BigDecimal("0"), new BigDecimal("3000"), new BigDecimal("0.03"), new BigDecimal("0")),
                new TaxBracket(new BigDecimal("3000"), new BigDecimal("12000"), new BigDecimal("0.10"), new BigDecimal("210")),
                new TaxBracket(new BigDecimal("12000"), new BigDecimal("25000"), new BigDecimal("0.20"), new BigDecimal("1410")),
                new TaxBracket(new BigDecimal("25000"), new BigDecimal("35000"), new BigDecimal("0.25"), new BigDecimal("2660")),
                new TaxBracket(new BigDecimal("35000"), new BigDecimal("55000"), new BigDecimal("0.30"), new BigDecimal("4410")),
                new TaxBracket(new BigDecimal("55000"), new BigDecimal("80000"), new BigDecimal("0.35"), new BigDecimal("7160")),
                new TaxBracket(new BigDecimal("80000"), null, new BigDecimal("0.45"), new BigDecimal("15160"))
        };
//
        for (TaxBracket bracket : taxBrackets) {
            if (bracket.min.compareTo(taxableIncome) <= 0 &&
                    (bracket.max == null || bracket.max.compareTo(taxableIncome) >= 0)) {
                BigDecimal taxableInRange = bracket.max == null ? taxableIncome : taxableIncome.subtract(bracket.min);
                BigDecimal tax = taxableInRange.multiply(bracket.rate).subtract(bracket.deduction);
                return tax.compareTo(BigDecimal.ZERO) < 0 ? BigDecimal.ZERO : tax.setScale(2, RoundingMode.HALF_UP);
            }
        }

        return BigDecimal.ZERO;
    }
//
//
//    // 内部类用于税率表
    private static class TaxBracket {
        BigDecimal min;
        BigDecimal max;
        BigDecimal rate;
        BigDecimal deduction;

        public TaxBracket(BigDecimal min, BigDecimal max, BigDecimal rate, BigDecimal deduction) {
            this.min = min;
            this.max = max;
            this.rate = rate;
            this.deduction = deduction;
        }
    }
    // 删除员工工资记录 - 根据ID删除
    @Operation(summary = "删除员工接口")
    @DeleteMapping("/delete/{id}")
    public Map<String, Object> deleteEmployee(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            // 检查是否存在该记录
            boolean exists = salaryService.existsById(id);
            if (!exists) {
                response.put("code", 404);
                response.put("message", "未找到该员工工资记录");
                return response;
            }

            // 执行删除
            salaryService.deleteById(id);
            response.put("code", 200);
            response.put("message", "删除成功");
            return response;
        } catch (Exception e) {
            response.put("code", 500);
            response.put("message", "删除失败: " + e.getMessage());
            return response;
        }
    }

    @PutMapping("/update")
    public Map<String, Object> update(@RequestBody SalaryManagementDTO salaryManagementDTO){
        Map<String, Object> response = new HashMap<>();
        SalaryManagement salaryManagement = new SalaryManagement();
        BeanUtils.copyProperties(salaryManagementDTO, salaryManagement);

        salaryManagement.setUpdatedAt(LocalDateTime.now());

        boolean over = salaryService.update(salaryManagement);
        if (!over) {
            response.put("code", 404);
            response.put("message", "删除失败");
            return response;
        }
        response.put("code", 200);
        response.put("message", "更新成功");
        return response;
    }
}
