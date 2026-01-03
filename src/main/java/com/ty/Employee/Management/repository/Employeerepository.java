package com.ty.Employee.Management.repository;

import com.ty.Employee.Management.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
    public interface Employeerepository extends JpaRepository<Employee,Long>{



    @Query("SELECT e FROM Employee e WHERE CAST(e.salary AS int) > 1000")
    List<Employee> findEmployeesWithSalaryGreaterThanThousand();


        Employee findByNameAndPassword(String name, String password);




}
