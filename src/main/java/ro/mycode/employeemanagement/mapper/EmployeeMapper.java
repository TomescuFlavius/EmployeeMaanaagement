package ro.mycode.employeemanagement.mapper;

import org.springframework.stereotype.Component;
import ro.mycode.employeemanagement.dtos.EmployeeCreateRequest;
import ro.mycode.employeemanagement.dtos.EmployeeResponse;
import ro.mycode.employeemanagement.models.Employee;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class EmployeeMapper {

    public Employee toEntity(EmployeeCreateRequest request) {
        return Employee.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .salary(request.salary())
                .build();
    }

    public EmployeeResponse toDto(Employee employee) {
        return EmployeeResponse.builder()
                .id(employee.getId())
                .firstName(employee.getFirstName())
                .lastName(employee.getLastName())
                .email(employee.getEmail())
                .salary(employee.getSalary())
                .build();
    }

    public List<EmployeeResponse> toDtoList(List<Employee> employees) {
        return employees.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
}