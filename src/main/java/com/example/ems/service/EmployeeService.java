package com.example.ems.service;

import com.example.ems.entity.Employee;
import com.example.ems.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    // Constructor injection for EmployeeRepository
    public EmployeeService(EmployeeRepository employeeRepository) {

        this.employeeRepository = employeeRepository;
    }

    public String getMessage() {
        return "Hello from Employee Service!";
    }

    public List<Employee> getAllEmployees() {

/*       Employee employee1 = new Employee(
               1L,
               "John",
               "john@gmail.com",
               "IT"
       );

       Employee employee2 = new Employee(
               2L,
               "Sarah",
               "sarah@gmail.com",
               "HR"
       );

       Employee employee3 = new Employee(
               3L,
               "David",
               "david@gmail.com",
               "Finance"
       );

       return Arrays.asList(employee1, employee2, employee3); */
       return employeeRepository.findAll();
   }


    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public Optional<Employee> updateEmployee(Long id, Employee updatedEmployee) {
        return employeeRepository.findById(id).map(employee -> {
            employee.setName(updatedEmployee.getName());
            employee.setEmail(updatedEmployee.getEmail());
            employee.setDepartment(updatedEmployee.getDepartment());
            return employeeRepository.save(employee);
        });
    }

    public boolean deleteEmployee(Long id) {
        Optional<Employee> employee = employeeRepository.findById(id);
        if (employee.isEmpty()) {
            return false;
        }

        employeeRepository.delete(employee.get());
        return true;
    }

}