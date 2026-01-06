package com.sanjay.firstcurd.controller;

import com.sanjay.firstcurd.entity.Employee;
import com.sanjay.firstcurd.service.EmployeeService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin("*")
public class Employeecontroller {

    private final EmployeeService employeeService;

    @GetMapping
    public String root() {
        return "API is up. POST to /api/employee";
    }

    @PostMapping("/employee")
    public Employee postEmployee(@RequestBody Employee employee) {
        return employeeService.postEmployee(employee);
    }

    @GetMapping("/employees")
    public List<Employee> getAllEmployees(){
        return employeeService.getAllEmployees();
    }

    @DeleteMapping("/employee/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id){
        try {
            employeeService.deleteEmployee(id);
            return new ResponseEntity<>("Employee with ID "+ id +"deleted successfully",HttpStatus.OK);
        } catch (EntityNotFoundException e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/employee/{id}")
    public ResponseEntity<?> getEmployeeById(@PathVariable Long id){
        Employee employee = employeeService.getEmployeeById(id);
        if(employee == null){
            return new ResponseEntity<>("Employee with ID "+ id +"not found",HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(employee,HttpStatus.OK);
    }

//    @PutMapping("/employee/{id}")
//    public ResponseEntity<?> updateEmployee(@PathVariable Long id, @RequestBody Employee employee){
//        try {
//            Employee updated = employeeService.updateEmployee(id, employee);
//            return new ResponseEntity<>(updated, HttpStatus.OK);
//        } catch (EntityNotFoundException e) {
//            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
//        }
//    }

    @PatchMapping("/employee/{id}")
    public ResponseEntity<?> updatedEmployee(@PathVariable Long id, @RequestBody Employee employee){
        Employee updatedEmployee = employeeService.updateEmployee(id, employee);

        if(updatedEmployee == null){
            return new ResponseEntity<>("Employee with ID "+ id +"not found",HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(updatedEmployee,HttpStatus.OK);
    }
}
