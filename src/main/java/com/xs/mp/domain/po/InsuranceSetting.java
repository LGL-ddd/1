package com.xs.mp.domain.po;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;

@Data
@TableName("insurance_setting")
public class InsuranceSetting {
    private Integer id;
    private String name;

    @TableField("company_rate")
    private BigDecimal companyRate;

    @TableField("personal_rate")
    private BigDecimal personalRate;

    @TableField("min_base")
    private BigDecimal minBase;

    @TableField("max_base")
    private BigDecimal maxBase;
}