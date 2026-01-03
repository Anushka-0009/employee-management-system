package com.ty.Employee.Management.controller;

import com.ty.Employee.Management.ExceptionHandler.Validation;
import com.ty.Employee.Management.Model.EmployeeModel;
import com.ty.Employee.Management.entity.Employee;
import com.ty.Employee.Management.response.ResponseHandler;
import com.ty.Employee.Management.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins="*")
@RestController
@RequestMapping("/employee")
public class Employeecontroller {

    private final EmployeeService employeeService;

    public Employeecontroller(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody EmployeeModel model) {
        EmployeeModel saved = employeeService.register(model);
        return ResponseHandler.generate(saved, "User registered successfully", HttpStatus.OK);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String>deleteById(@PathVariable Long id){
        employeeService.delete(id);
        return ResponseEntity.ok("User with ID " +id+" deleted successfully.");

    }
    @GetMapping("/list")
    public ResponseEntity<List<Employee>> getList() {
        List<Employee> sampleList = employeeService.getList();
        return ResponseEntity.ok(sampleList);
    }
    @PutMapping("list/{id}")
    public ResponseEntity<?> update(@RequestBody EmployeeModel employeesModel, @PathVariable("id")Long id){

        try {
            employeeService.update(employeesModel,id);
            return ResponseHandler.generate(null,"User updated successfully",HttpStatus.OK);
        }catch (Validation e){
            return ResponseHandler.generate(e.getError(),"failed",HttpStatus.BAD_REQUEST);
        }
    }
    @GetMapping("/users/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        Employee user = employeeService.find(id);
        return ResponseEntity.ok(user);
    }
    @PostMapping ("/login")
    public ResponseEntity<?>login(@RequestBody EmployeeModel employeesModel){
        try {
            employeeService.login(employeesModel);
            return ResponseHandler.generate(null,"login successful",HttpStatus.OK);
        }catch (Validation e){
            return ResponseHandler.generate(e.getError(),"failed",HttpStatus.BAD_REQUEST);
        }



        }


    @GetMapping("/salaryList")
    public ResponseEntity<List<Employee>> getSalaryList() {
        List<Employee> employees = employeeService.getSalaryList();
        return new ResponseEntity<>(employees, HttpStatus.OK);
    }
}
