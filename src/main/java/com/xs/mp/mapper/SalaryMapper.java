package com.xs.mp.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xs.mp.domain.po.Salary;
import com.xs.mp.domain.po.SalaryManagement;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SalaryMapper extends BaseMapper<Salary> {

    @Select("select * from ")
    List<SalaryManagement> findAll();
}