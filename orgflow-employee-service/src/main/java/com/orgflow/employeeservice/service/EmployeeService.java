package com.orgflow.employeeservice.service;
import com.orgflow.employeeservice.model.Employee;
import java.util.List;
import java.util.Optional;

public interface EmployeeService {
    Employee createEmployee(Employee employee);
    Optional<Employee> getEmployeeById(Long id);
    List<Employee> getAllEmployees();
    Employee updateEmployee(Long id, Employee employeeDetails);
    void deleteEmployee(Long id);
    Optional<Employee> getEmployeeByEmail(String email);
    Employee assignManager(Long employeeId, Long managerId);
}
