package com.xs.mp.domain.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
@TableName("salary")
public class Salary {

    @TableId(type = IdType.AUTO)
    private Integer id;

    @TableField("employee_id")
    private Integer employeeId;

    @TableField("ym")
    private String yearMonth;

    @TableField("base_salary")
    private BigDecimal baseSalary;
    private BigDecimal bonus;
    private BigDecimal allowance;
    private BigDecimal insurance;
    private BigDecimal tax;

    @TableField("net_salary")
    private BigDecimal netSalary;
}