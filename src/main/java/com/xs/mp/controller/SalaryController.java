package com.xs.mp.controller;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.log.Log;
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
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@Slf4j
@Tag(name = "员工工资接口")
@RestController
@RequestMapping("/salary")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // 允许前端源访问该Controller下的所有接口
public class SalaryController {

    private final SalaryService salaryService;
    private final EmployeeService  employeeService;
    private final SalaryMapper salaryMapper;

    @Operation(summary = "新增员工接口")  // 替换原来的 @ApiOperation
    @PostMapping("/employee/add")
    public ResponseEntity<String> saveEmployee(
            @Parameter(description = "员工表单数据") @RequestBody EmployeeDTO employeeDTO) {
        log.info("新增员工：{}", employeeDTO);
        // 添加 @RequestBody
        Employee employee = BeanUtil.copyProperties(employeeDTO, Employee.class);
        if (employeeService.getById(employee.getId()) == null) {        employeeService.save(employee);
        }else{
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("status", 404);
            errorResponse.put("message", "员工已存在");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse.toString());
        }
        return ResponseEntity.ok("员工添加成功");
    }

    @Operation(summary = "录入工资并计算社保与个税")
    @PostMapping("/calculate")
    public ResponseEntity<String> calculate(@RequestBody SalaryInputDTO dto) {
        salaryService.calculateAndSaveSalary(dto);
        return ResponseEntity.ok("工资计算并保存成功");
    }

    @Operation(summary = "查询员工工资记录")
    @GetMapping("/calculate")
    public ResponseEntity<?> list(@RequestParam Integer employeeId) {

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

    @Operation(summary = "根据年月查询所有员工工资条")
    @GetMapping("/month/{yearMonth}")
    public ResponseEntity<?> getSalaryByMonth(
            @Parameter(description = "年月，格式为 yyyy-MM", example = "2024-05", required = true)
            @PathVariable String yearMonth) {

        try {
            // 1. 使用MyBatis Plus的Wrapper构建查询条件
            List<Salary> salaryList = salaryMapper.selectList(
                    Wrappers.lambdaQuery(Salary.class)
                            .eq(Salary::getYearMonth, yearMonth) // 匹配年月
                            .orderByAsc(Salary::getEmployeeId)   // 按员工ID排序
            );

            // 2. 如果查询结果为空，返回友好提示
            if (salaryList.isEmpty()) {
                Map<String, Object> response = new HashMap<>();
                response.put("status", 200);
                response.put("message", yearMonth + "月份暂无工资记录");
                response.put("data", Collections.emptyList());
                return ResponseEntity.ok(response);
            }

            // 3. 将Salary实体列表转换为SalaryVo视图对象列表
            List<SalaryVo> voList = salaryList.stream()
                    .map(salary -> BeanUtil.copyProperties(salary, SalaryVo.class))
                    .collect(Collectors.toList());

            // 4. 返回查询结果
            return ResponseEntity.ok(voList);

        } catch (Exception e) {
            // 5. 异常处理
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("status", 500);
            errorResponse.put("message", "查询失败: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
}