package com.xs.mp.controller;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.xs.mp.domain.dto.EmployeeDTO;
import com.xs.mp.domain.dto.SalaryInputDTO;
import com.xs.mp.domain.po.Employee;
import com.xs.mp.domain.po.Salary;
import com.xs.mp.domain.vo.SalaryVo;
import com.xs.mp.mapper.SalaryMapper;
import com.xs.mp.service.EmployeeService;
import com.xs.mp.service.SalaryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@Tag(name = "员工工资接口")
@RestController
@RequestMapping("/salary")
@RequiredArgsConstructor
public class SalaryController {

    private final SalaryService salaryService;
    private final EmployeeService  employeeService;
    private final SalaryMapper salaryMapper;

    @Operation(summary = "新增员工接口")  // 替换原来的 @ApiOperation
    @PostMapping("/employee/add")
    public void saveEmployee(
            @Parameter(description = "员工表单数据") @RequestBody EmployeeDTO employeeDTO) {
        // 添加 @RequestBody
        Employee employee = BeanUtil.copyProperties(employeeDTO, Employee.class);
        employeeService.save(employee);
    }

    @Operation(summary = "录入工资并计算社保与个税")
    @PostMapping("/calculate")
    public ResponseEntity<String> calculate(@RequestBody SalaryInputDTO dto) {
        salaryService.calculateAndSaveSalary(dto);
        return ResponseEntity.ok("工资计算并保存成功");
    }

    @Operation(summary = "查询员工工资记录")
    @GetMapping("/calculate/{employeeId}")
    public ResponseEntity<?> list(@PathVariable Integer employeeId) {

        // 1. 检查员工是否存在
        if (salaryService.getById(employeeId) == null) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("status", 404);
            errorResponse.put("message", "员工不存在，ID: " + employeeId);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
        }

        List<Salary> salaryList = salaryMapper.selectList(
                Wrappers.lambdaQuery(Salary.class)
                        .eq(Salary::getEmployeeId, employeeId)
                        .orderByDesc(Salary::getYearMonth)
        );
        List<SalaryVo> voList = salaryList.stream()
                .map(s -> BeanUtil.copyProperties(s, SalaryVo.class))
                .collect(Collectors.toList());
        return ResponseEntity.ok(voList);
    }
}