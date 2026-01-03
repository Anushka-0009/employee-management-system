package com.ty.Employee.Management.service;

import com.ty.Employee.Management.ExceptionHandler.UserNotFound;
import com.ty.Employee.Management.ExceptionHandler.Validation;
import com.ty.Employee.Management.Model.EmployeeModel;
import com.ty.Employee.Management.entity.Employee;
import com.ty.Employee.Management.repository.Employeerepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class EmployeeService implements EmployeeServiceImplement {
    private Employeerepository employeerepository;

    public EmployeeService(Employeerepository employeerepository) {
        this.employeerepository = employeerepository;
    }

    @Override
    public EmployeeModel register(EmployeeModel employeeModel) {
        List<String> error = new ArrayList<>();
        Employee employee = new Employee();
        employee.setId(employeeModel.getId());

        employee.setName(employeeModel.getName());
        employee.setEmail(employeeModel.getEmail());
        employee.setPassword(employeeModel.getPassword());
        employee.setSalary(employeeModel.getSalary());
        employeerepository.save(employee);
        return employeeModel;

    }

    @Override
    public void login(EmployeeModel employeeModel) {
        List<String> error = new ArrayList<>();
        Employee employee = employeerepository.findByNameAndPassword(employeeModel.getEmail(),employeeModel.getPassword());
        if(employee!=null){
            error.add("invalidmail id");
        }
        if(!error.isEmpty()){
            throw new Validation(error,"error");
        }


    }

    @Override
    public Employee EmployeeFind(Long id) {
        return null;
    }
    @Override
    public List<Employee>getSalaryList(){
        return employeerepository.findEmployeesWithSalaryGreaterThanThousand();
    }

    @Override
    public Employee update(EmployeeModel employeeModel, Long id) {
        List<String>error = new ArrayList<>();
        if(employeeModel.getName()==null||employeeModel.getName().isEmpty()){
            error.add("Name is empty");
        }

        if(!error.isEmpty()){
            throw new Validation(error,"error");
        }
        Employee sample = employeerepository.findById(id).orElseThrow(() -> new UserNotFound("clint not found "+id));
        sample.setName(employeeModel.getName());
        sample.setPassword(employeeModel.getPassword());
        sample.setEmail(employeeModel.getEmail());
        return employeerepository.save(sample);
    }
    public Employee find(Long id) {
        return employeerepository.findById(id).orElseThrow(()-> new UserNotFound("client not found "+ id));

    }



    @Override
    public List<Employee> getList() {
        return employeerepository.findAll();


    }

    @Override
    public void delete(Long id) {
        if (!employeerepository.existsById(id)){
            throw new UserNotFound("User not found with id: " + id);
        }
        employeerepository.deleteById(id);
    }
}