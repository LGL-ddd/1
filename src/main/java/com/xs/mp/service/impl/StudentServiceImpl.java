package com.xs.mp.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xs.mp.domain.po.Student;
import com.xs.mp.service.StudentService;
import com.xs.mp.mapper.StudentMapper;
import org.springframework.stereotype.Service;

import java.sql.SQLSyntaxErrorException;

/**
* @author Mboy
* @description 针对表【student】的数据库操作Service实现
* @createDate 2025-07-22 16:48:49
*/
@Service
public class StudentServiceImpl extends ServiceImpl<StudentMapper, Student>
    implements StudentService {

    @Override
    public void deductFee(Integer id, Integer money) {
        //1.查询用户
        Student student = this.getById(id);
        //2.校验用户状态
        if (student == null || student.getStatus() == 1) {

            throw new RuntimeException("学生状态异常");
        }
        if (student.getFee() < money) {
            throw new RuntimeException("学费低于扣减数额");
        }
        //3.减免学费
        baseMapper.deductFee(id,money);
    }
}




