package com.javaguides.ems_backend.mapper;

import com.javaguides.ems_backend.dto.EmployeeDto;
import com.javaguides.ems_backend.entity.Employee;

public class EmployeeMapper {

    // Map Employee entity to EmployeeDto with only firstName and email (no id)
    public static EmployeeDto mapToEmployeeDto(Employee employee) {
        return new EmployeeDto(
                employee.getFirstName(), // Only return firstName
                employee.getEmail()      // Only return email
        );
    }

    // Map EmployeeDto to Employee entity
    public static Employee mapToEmployee(EmployeeDto employeeDto) {
        return new Employee(
                null,                    // Do not pass id, it will be auto-generated
                employeeDto.getFirstName(),
                employeeDto.getLastName(),
                employeeDto.getEmail()
        );
    }
}
