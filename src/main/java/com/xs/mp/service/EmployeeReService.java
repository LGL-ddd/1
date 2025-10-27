package com.xs.mp.service;

import com.xs.mp.domain.po.SalaryManagement;

import java.util.List;

public interface EmployeeReService{


    /**
     * 查询所有员工薪资信息
     */
    List<SalaryManagement> findAll();

    SalaryManagement findByEmployeeId(String employeeId);

    boolean insert(SalaryManagement employee);

    boolean existsById(Long id);

    void deleteById(Long id);

    boolean update(SalaryManagement salaryManagement);
}
