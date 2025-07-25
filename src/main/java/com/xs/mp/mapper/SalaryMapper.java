package com.xs.mp.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xs.mp.domain.po.Salary;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SalaryMapper extends BaseMapper<Salary> {

}