package com.xs.mp.domain.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.sql.Date;

@Data
@TableName("employee")
public class Employee {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String name;
    private BigDecimal baseSalary;
    @TableField("id_card")
    private String idCard;
    private Date hireDate;
    private Integer status;
}