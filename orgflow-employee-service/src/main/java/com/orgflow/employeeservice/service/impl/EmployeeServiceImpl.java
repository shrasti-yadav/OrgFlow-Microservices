package com.orgflow.employeeservice.service.impl;
import com.orgflow.employeeservice.model.Employee;
import com.orgflow.employeeservice.repository.EmployeeRepository;
import com.orgflow.employeeservice.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository employeeRepository;
    @Override public Employee createEmployee(Employee employee) { return employeeRepository.save(employee); }
    @Override public Optional<Employee> getEmployeeById(Long id) { return employeeRepository.findById(id); }
    @Override public List<Employee> getAllEmployees() { return employeeRepository.findAll(); }
    @Override public Employee updateEmployee(Long id, Employee details) {
        Employee emp = employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        emp.setFirstName(details.getFirstName()); emp.setLastName(details.getLastName());
        emp.setEmail(details.getEmail()); emp.setDepartment(details.getDepartment());
        emp.setDesignation(details.getDesignation()); emp.setSkills(details.getSkills());
        return employeeRepository.save(emp);
    }
    @Override public void deleteEmployee(Long id) { employeeRepository.deleteById(id); }
    @Override public Optional<Employee> getEmployeeByEmail(String email) { return employeeRepository.findByEmail(email); }
    @Override public Employee assignManager(Long empId, Long mgrId) {
        Employee emp = employeeRepository.findById(empId).orElseThrow(() -> new RuntimeException("Employee not found"));
        Employee mgr = employeeRepository.findById(mgrId).orElseThrow(() -> new RuntimeException("Manager not found"));
        emp.setManager(mgr); return employeeRepository.save(emp);
    }
}
