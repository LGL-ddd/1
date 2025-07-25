package com.xs.mp.domain.po;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;

@Data
@TableName("tax_rate")
public class TaxRate {
    private Integer id;

    @TableField("min_income")
    private BigDecimal minIncome;

    @TableField("max_income")
    private BigDecimal maxIncome;

    private BigDecimal rate;

    @TableField("quick_deduction")
    private BigDecimal quickDeduction;
}