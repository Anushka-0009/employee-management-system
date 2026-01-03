package com.ty.Employee.Management.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeModel{


        private long id;
        private String name;
        private String email;
        private String password;
        private String salary;

    }

