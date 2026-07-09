package com.orgflow.employeeservice.controller;
import com.orgflow.employeeservice.model.Employee;
import com.orgflow.employeeservice.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;
    @PostMapping public ResponseEntity<Employee> create(@RequestBody Employee e) { return ResponseEntity.ok(employeeService.createEmployee(e)); }
    @GetMapping public ResponseEntity<List<Employee>> getAll() { return ResponseEntity.ok(employeeService.getAllEmployees()); }
    @GetMapping("/{id}") public ResponseEntity<Employee> getById(@PathVariable Long id) { return employeeService.getEmployeeById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
}
