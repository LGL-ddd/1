package com.xs.mp.service;

import com.xs.mp.domain.po.Student;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author Mboy
* @description 针对表【student】的数据库操作Service
* @createDate 2025-07-22 16:48:49
*/
public interface StudentService extends IService<Student> {

    void deductFee(Integer id, Integer money);
}
