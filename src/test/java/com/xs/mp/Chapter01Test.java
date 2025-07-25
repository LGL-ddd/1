package com.xs.mp;

import com.xs.mp.domain.po.Student;
import com.xs.mp.mapper.StudentMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class Chapter01Test {

    @Autowired
    private StudentMapper studentMapper;

    @Test
    public void test() {
        Student student = new Student();
        student.setName("zhangsan");
        studentMapper.insert(student);

    }
}
