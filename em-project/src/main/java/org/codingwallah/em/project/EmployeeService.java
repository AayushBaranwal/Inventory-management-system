package org.codingwallah.em.project;

import java.util.List;

import org.springframework.stereotype.Service;
@Service
public interface EmployeeService {

    String creatEmployee(Employee employee);
    List<Employee> readEmployee();
    boolean deleteEmployee(Long id);
    String updateEmployee(Long id, Employee employee);
    Employee readEmployees(Long id);
    
}
