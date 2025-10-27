package com.xs.mp.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xs.mp.domain.dto.SalaryManagementDTO;
import com.xs.mp.domain.po.SalaryManagement;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;


@Mapper
public interface SalaryManagementMapper extends BaseMapper<SalaryManagement> {
//    List<SalaryManagementDTO> findAll();
//    @Select("SELECT * FROM salary_management WHERE employee_id = #{employeeId}")
    SalaryManagement findByEmployeeId(@Param("employeeId") String employeeId);

    /**
     * 根据主键ID判断记录是否存在
     * @param id 主键ID
     * @return 存在返回true，不存在返回false
     */
    @Select("SELECT COUNT(1) FROM salary_management WHERE id = #{id}")
    boolean existsById(@Param("id") Long id);

    boolean update(SalaryManagement salaryManagement);


//    SalaryManagementDTO save(@Param("employee") SalaryManagementDTO employee);
}