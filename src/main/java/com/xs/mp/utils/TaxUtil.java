package com.xs.mp.utils;

import com.xs.mp.domain.po.TaxRate;

import java.math.BigDecimal;
import java.util.List;

public class TaxUtil {
    public static BigDecimal calculateTax(BigDecimal taxableIncome, List<TaxRate> rates) {
        for (TaxRate rate : rates) {
            if (rate.getMaxIncome() == null || taxableIncome.compareTo(rate.getMaxIncome()) <= 0) {
                return taxableIncome.multiply(rate.getRate().divide(BigDecimal.valueOf(100)))
                        .subtract(rate.getQuickDeduction()).max(BigDecimal.ZERO);
            }
        }
        return BigDecimal.ZERO;
    }
}