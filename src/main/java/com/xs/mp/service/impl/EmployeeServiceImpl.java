package com.xs.mp.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xs.mp.domain.po.Employee;
import com.xs.mp.domain.po.Salary;
import com.xs.mp.mapper.EmployeeMapper;
import com.xs.mp.service.EmployeeService;
import com.xs.mp.service.SalaryService;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl extends ServiceImpl<EmployeeMapper, Employee> implements EmployeeService {
}
