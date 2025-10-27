package com.xs.mp.service.impl;

import com.xs.mp.domain.po.SalaryManagement;
import com.xs.mp.mapper.SalaryManagementMapper;
import com.xs.mp.service.EmployeeReService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("employeeReService")
public class EmployeeReServiceImpl implements EmployeeReService {

    @Autowired
    private SalaryManagementMapper salary;

    public List<SalaryManagement> findAll() {
        List<SalaryManagement> salaryManagementDTOS = salary.selectList(null);
        return salaryManagementDTOS;
    }

    public SalaryManagement findByEmployeeId(String employeeId) {
        if (employeeId == null || employeeId.trim().isEmpty()) {
            throw new RuntimeException("员工工号不能为空");
        }
        SalaryManagement salaryManagement = salary.findByEmployeeId(employeeId);
        return salaryManagement;
    }

    public boolean insert(SalaryManagement employee) {
        // 使用 MyBatis-Plus 自带的 insert 方法
        // 这个方法会自动处理主键回填
        int result = salary.insert(employee);
        return result > 0;
    }

    @Override
    public boolean existsById(Long id) {
        boolean exists = salary.existsById(id);
        return exists;
    }

    @Override
    public void deleteById(Long id) {
        salary.deleteById(id);
    }

    @Override
    public boolean update(SalaryManagement salaryManagement) {
        boolean ok = salary.update(salaryManagement);
        return ok;
    }


}
