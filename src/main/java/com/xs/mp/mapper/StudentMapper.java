package com.xs.mp.mapper;

import com.xs.mp.domain.po.Student;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

/**
* @author Mboy
* @description 针对表【student】的数据库操作Mapper
* @createDate 2025-07-22 16:48:49
* @Entity generator.domain.Student
*/
//不必理会
@Mapper
public interface StudentMapper extends BaseMapper<Student> {

    @Update("UPDATE student SET tuition_fee = tuition_fee - #{money} WHERE id = #{id}")
    void deductFee(@Param("id") Integer id,@Param("money") Integer money);
}




