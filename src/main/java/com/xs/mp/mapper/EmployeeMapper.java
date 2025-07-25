package com.xs.mp.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xs.mp.domain.po.Employee;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface EmployeeMapper extends BaseMapper<Employee> {}