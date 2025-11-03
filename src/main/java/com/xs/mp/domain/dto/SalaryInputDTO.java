package com.xs.mp.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Schema(description = "员工表单数据传输对象")
public class SalaryInputDTO {
    @Schema(description = "员工ID")
    private Integer employeeId;
    @Schema(description = "员工工资年月", example = "2025-03")
    private String yearMonth;
    @Schema(description = "员工奖金")
    private BigDecimal bonus;
    @Schema(description = "员工补贴")
    private BigDecimal allowance;
    @Schema(description = "扣款")
    private BigDecimal deductions;
    @Schema(description = "扣款说明")
    private String deductionRemark;
}
