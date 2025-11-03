package com.xs.mp.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Schema(description = "学生视图对象")
public class SalaryVo {

    @Schema(description = "序号", example = "0")
    private Integer id;
    @Schema(description = "员工ID", example = "1001")
    private Integer employeeId;
    @Schema(description = "员工工资年月", example = "2005-3")
    private String yearMonth;
    @Schema(description = "员工基础工资", example = "20000")
    private BigDecimal baseSalary;
    @Schema(description = "员工奖金", example = "2000")
    private BigDecimal bonus;
    @Schema(description = "员工补贴", example = "1500")
    private BigDecimal allowance;
    @Schema(description = "社保总额", example = "2500")
    private BigDecimal insurance;
    @Schema(description = "个税", example = "5000")
    private BigDecimal tax;
    @Schema(description = "实发工资", example = "20000")
    private BigDecimal netSalary;
    @Schema(description = "扣款", example = "3000")
    private BigDecimal deductions;
    @Schema(description = "扣款说明", example = "迟到")
    private String deductionRemark;
    @Schema(description = "税前工资", example = "20000")
    private BigDecimal grossSalary;


}