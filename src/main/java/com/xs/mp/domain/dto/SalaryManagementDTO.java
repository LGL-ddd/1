package com.xs.mp.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SalaryManagementDTO {

    private Integer id;
    private String employeeId;
    private String name;
    private String department;
    private String position;
    private BigDecimal baseSalary;
    private BigDecimal performanceSalary;
    private BigDecimal mealAllowance;
    private BigDecimal communicationAllowance;
    private BigDecimal transportationAllowance;
    private BigDecimal deductionAmount;
    private String deductionReason;
    private BigDecimal socialSecurity;
    private BigDecimal housingFund;
    private BigDecimal grossSalary;
    private BigDecimal incomeTax;
    private BigDecimal netSalary;
    private LocalDate paymentDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    /**
     * 计算应发工资
     */
    public BigDecimal calculateGrossSalary() {
        return getSafeBigDecimal(baseSalary)
                .add(getSafeBigDecimal(performanceSalary))
                .add(getSafeBigDecimal(mealAllowance))
                .add(getSafeBigDecimal(communicationAllowance))
                .add(getSafeBigDecimal(transportationAllowance));
    }

    /**
     * 计算实发工资
     */
    public BigDecimal calculateNetSalary() {
        return calculateGrossSalary()
                .subtract(getSafeBigDecimal(deductionAmount))
                .subtract(getSafeBigDecimal(socialSecurity))
                .subtract(getSafeBigDecimal(housingFund))
                .subtract(getSafeBigDecimal(incomeTax));
    }

    /**
     * 自动计算并设置工资字段
     */
    public void calculateAndSetSalary() {
        this.grossSalary = calculateGrossSalary();
        this.netSalary = calculateNetSalary();
    }

    private BigDecimal getSafeBigDecimal(BigDecimal value) {
        return value != null ? value : BigDecimal.ZERO;
    }
}