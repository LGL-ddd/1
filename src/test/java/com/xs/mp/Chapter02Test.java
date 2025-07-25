package com.xs.mp;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xs.mp.domain.po.Student;
import com.xs.mp.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class Chapter02Test {

    @Autowired
    private StudentService studentService;
    @Test
    public void test() {
        Student student = new Student();
        student.setName("wangwu06");
        student.setFee(5200);
        student.setAddress("重庆");
        student.setStatus(1);
        boolean isTrue = studentService.save(student);
        System.out.println("最后结果是"+isTrue);

    }

    //查询一条记录
    @Test
    public void test02() {
        LambdaQueryWrapper<Student> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(Student::getName, "x");
        Student result = studentService.getOne(queryWrapper);
        System.out.println("最后结果是"+result);

    }
}
