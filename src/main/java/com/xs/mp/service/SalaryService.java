package com.xs.mp.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xs.mp.domain.dto.SalaryInputDTO;
import com.xs.mp.domain.po.Salary;

import java.math.BigDecimal;

public interface SalaryService extends IService<Salary> {
    void calculateAndSaveSalary(SalaryInputDTO dto);

    BigDecimal calculateInsurance(BigDecimal baseSalary);

    BigDecimal calculateTax(BigDecimal taxableIncome);
}