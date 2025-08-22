//package com.xs.mp.controller;
//
//
//import cn.hutool.core.bean.BeanUtil;
//import com.xs.mp.domain.dto.StudentFormDTO;
//import com.xs.mp.domain.po.Student;
//import com.xs.mp.domain.vo.StudentVo;
//import com.xs.mp.service.StudentService;
//import io.swagger.annotations.Api;
//import io.swagger.annotations.ApiOperation;
//import io.swagger.annotations.ApiParam;
//import lombok.RequiredArgsConstructor;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@Api(tags = "学生管理接口")
//@RequestMapping("/students")
//@RestController
////需要注入的成员变量才能注入，加final
////不建议使用@Autowired
//@RequiredArgsConstructor
//public class StudentController {
//
//    private final StudentService studentService;
//
//    @ApiOperation("新增学生接口")
//    @PostMapping
//    public void saveStudent(StudentFormDTO studentDTO) {
//        //1.把DTO拷贝到PO
//        Student student = BeanUtil.copyProperties(studentDTO, Student.class);
//        //2.新增
//        studentService.save(student);
//
//    }
//
//    @ApiOperation("删除学生接口")
//    @DeleteMapping("{id}")
//    public void deleteStudentById(@ApiParam("用户id") @PathVariable("id") Integer id) {
//        studentService.removeById(id);
//    }
//
//    @ApiOperation("根据id查询学生接口")
//    @GetMapping("{id}")
//    public StudentVo queryStudentById(@ApiParam("用户id") @PathVariable("id") Integer id) {
//        //1.查询用户po
//        Student student = studentService.getById(id);
//        //2.把PO拷贝到VO
//        return BeanUtil.copyProperties(student, StudentVo.class);
//
//    }
//
//
//    @ApiOperation("根据id批量查询学生接口")
//    @GetMapping
//    public List<StudentVo> queryStudentById(@ApiParam("用户id集合") @RequestParam("ids") List<Integer> ids) {
//        //1.查询用户po
//        List<Student> students = studentService.listByIds(ids);
//        //2.把PO拷贝到VO
//        return BeanUtil.copyToList(students, StudentVo.class);
//
//    }
//
//    @ApiOperation("减免学生学费接口")
//    @PutMapping("/{id}/deduction/{money}")
//    public void deductFee(@ApiParam("用户id") @PathVariable("id") Integer id,
//                          @ApiParam("扣减金额") @PathVariable("money") Integer money) {
//
//        studentService.deductFee(id,money);
//
//    }
//
//}



//这个包为测试包不必理会！！！！！！！！

package com.xs.mp.controller;
import cn.hutool.core.bean.BeanUtil;
import com.xs.mp.domain.dto.StudentFormDTO;
import com.xs.mp.domain.po.Student;
import com.xs.mp.domain.vo.StudentVo;
import com.xs.mp.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "学生管理接口")  // 替换原来的 @Api
@RequestMapping("/students")
@RestController
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @Operation(summary = "新增学生接口")  // 替换原来的 @ApiOperation
    @PostMapping
    public void saveStudent(
            @Parameter(description = "学生表单数据") @RequestBody StudentFormDTO studentDTO) {
        // 添加 @RequestBody
        Student student = BeanUtil.copyProperties(studentDTO, Student.class);
        studentService.save(student);
    }

    @Operation(summary = "删除学生接口")
    @DeleteMapping("{id}")
    public void deleteStudentById(
            @Parameter(description = "用户id", required = true) @PathVariable("id") Integer id) {
        studentService.removeById(id);
    }

    @Operation(summary = "根据id查询学生接口")
    @GetMapping("{id}")
    public StudentVo queryStudentById(
            @Parameter(description = "用户id", required = true) @PathVariable("id") Integer id) {
        Student student = studentService.getById(id);
        return BeanUtil.copyProperties(student, StudentVo.class);
    }

    @Operation(summary = "根据id批量查询学生接口")
    @GetMapping("/batch")
    public List<StudentVo> queryStudentByIds(
            @Parameter(description = "用户id集合", required = true) @RequestParam("ids") List<Integer> ids) {
        List<Student> students = studentService.listByIds(ids);
        return BeanUtil.copyToList(students, StudentVo.class);
    }

    @Operation(summary = "减免学生学费接口")
    @PutMapping("/{id}/deduction/{money}")
    public void deductFee(
            @Parameter(description = "用户id", required = true) @PathVariable("id") Integer id,
            @Parameter(description = "扣减金额", required = true) @PathVariable("money") Integer money) {
        studentService.deductFee(id, money);
    }

    @Operation(summary = "查询所有学生接口")
    @GetMapping
    public List<StudentVo> queryAllStudents() {
        // 1. 查询所有用户po
        List<Student> students = studentService.list(); // 使用MyBatis Plus的list()方法查询所有
        // 2. 把PO列表拷贝到VO列表
        return BeanUtil.copyToList(students, StudentVo.class);
    }
}