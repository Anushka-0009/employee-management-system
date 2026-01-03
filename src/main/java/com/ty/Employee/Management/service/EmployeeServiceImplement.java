package com.ty.Employee.Management.service;

import com.ty.Employee.Management.Model.EmployeeModel;
import com.ty.Employee.Management.entity.Employee;

import java.util.List;

public interface EmployeeServiceImplement {
    EmployeeModel register(EmployeeModel employeeModel);
    void login(EmployeeModel employeeModel);
    Employee EmployeeFind(Long id);

    List<Employee>getSalaryList();

    Employee update (EmployeeModel employeeModel, Long id);
    List<Employee> getList();
    void delete(Long id);
}
