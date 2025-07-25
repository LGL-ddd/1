package com.xs.mp.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Schema(description = "新增员工对象")
public class EmployeeDTO {

    @Schema(description = "员工ID（新增时可省略）", example = "1")
    private Integer id;

    @Schema(description = "员工姓名", example = "zhangsan")
    private String name;

    @Schema(description = "身份证号码", example = "110101199001017777")
    private String idCard;

    @Schema(description = "基本工资", example = "10000")
    private BigDecimal baseSalary;

    @Schema(description = "入职时间", example = "2025-07-24")
    private LocalDate hireDate;

    @Schema(
            description = "员工状态（1：在职，0：离职）",
            example = "1",
            allowableValues = {"0", "1"},
            defaultValue = "1"
    )
    private Integer status;
}
