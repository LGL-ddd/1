package com.xs.mp.domain.po;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Comment;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "salary_management")  // 修改为更合适的表名
public class SalaryManagement {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Comment("主键ID（自增）")
    private Integer id;

    @Column(name = "employee_id", nullable = false, length = 50, unique = true)
    @Comment("员工工号")
    private String employeeId;

    @Column(name = "name", nullable = false, length = 100)
    @Comment("员工姓名")
    private String name;

    @Column(name = "department", nullable = false, length = 100)
    @Comment("所属部门")
    private String department;

    @Column(name = "position", nullable = false, length = 100)
    @Comment("职位")
    private String position;

    @Column(name = "base_salary", nullable = false, precision = 10, scale = 2)
    @Comment("基本工资")
    private BigDecimal baseSalary;

    @Column(name = "performance_salary", nullable = false, precision = 10, scale = 2)
    @Comment("绩效工资")
    private BigDecimal performanceSalary;

    @Column(name = "meal_allowance", nullable = false, precision = 10, scale = 2)
    @Comment("餐补")
    private BigDecimal mealAllowance;

    @Column(name = "communication_allowance", nullable = false, precision = 10, scale = 2)
    @Comment("通讯补贴")
    private BigDecimal communicationAllowance;

    @Column(name = "transportation_allowance", nullable = false, precision = 10, scale = 2)
    @Comment("交通补贴")
    private BigDecimal transportationAllowance;

    @Column(name = "deduction_amount", nullable = false, precision = 10, scale = 2)
    @Comment("扣款金额")
    private BigDecimal deductionAmount;

    @Column(name = "deduction_reason", length = 255)
    @Comment("扣款说明")
    private String deductionReason;

    @Column(name = "social_security", nullable = false, precision = 10, scale = 2)
    @Comment("社保（五险）")
    private BigDecimal socialSecurity;

    @Column(name = "housing_fund", nullable = false, precision = 10, scale = 2)
    @Comment("公积金")
    private BigDecimal housingFund;

    @Column(name = "gross_salary", nullable = false, precision = 10, scale = 2)
    @Comment("应发总额（税前工资）")
    private BigDecimal grossSalary;

    @Column(name = "income_tax", nullable = false, precision = 10, scale = 2)
    @Comment("个人所得税")
    private BigDecimal incomeTax;

    @Column(name = "net_salary", nullable = false, precision = 10, scale = 2)
    @Comment("实发总额（税后工资）")
    private BigDecimal netSalary;

    @Column(name = "payment_date")
    @Comment("工资发放日期")
    private LocalDate paymentDate;

    @Column(name = "created_at")
    @Comment("记录创建时间")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    @Comment("记录最后更新时间")
    private LocalDateTime updatedAt;


}
