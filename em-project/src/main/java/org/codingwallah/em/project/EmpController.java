package org.codingwallah.em.project;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin("http://localhost:3000/")
public class EmpController {

    // List<Employee> employees = new ArrayList<>();
    @Autowired
    EmployeeService employeeService;
    // EmployeeService employeeService = new EmployeeServiceImpl();

    @GetMapping("employees")
    public List<Employee> getAllEmployees() {
    
        return employeeService.readEmployee();
    }

    @GetMapping("employees/{id}")
    public Employee getEmployeeById(@PathVariable Long id) {
    
        return employeeService.readEmployees(id);
    }

    @PostMapping("employees")
    public String createEmployee(@RequestBody Employee employee){ 
        // employees.add(employee);
       return  employeeService.creatEmployee(employee);
    }

    @DeleteMapping("employees/{id}")
    public String deleteEmployee(@PathVariable Long id){
        if (employeeService.deleteEmployee(id)) 
          return "Deleted Successfully";
        return "Not found";  
        
    } 

    @PutMapping("employees/{id}")
    public String putMethodName(@PathVariable Long id, @RequestBody Employee employee){
        return employeeService.updateEmployee(id, employee);
    }
}
