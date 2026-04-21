package net.raabetech.ems.mapper;

import net.raabetech.ems.dto.EmployeeDto;
import net.raabetech.ems.entity.Employee;

public class EmployeeMapper {
    public static EmployeeDto mapToEmployeeDto(Employee employee){
        return  new EmployeeDto(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail()
        );
    }

    public static Employee mapToEmployee(EmployeeDto employeeDto){
        return  new Employee(
                employeeDto.getId(),
                employeeDto.getFirstname(),
                employeeDto.getLastName(),
                employeeDto.getEmail()
        );
    }
}
