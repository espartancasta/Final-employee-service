package com.employee.service;

import java.util.List;
import com.employee.entity.Employee;

// Esta interfaz define los métodos que ofrecerá el servicio.
// En este caso, solo tiene un método para obtener todos los empleados.
public interface EmployeeService {

    // Método que devuelve una lista de empleados //
    List<Employee> fetchAllEmployees();
    Employee findById(Long id);
    Employee createEmployee(Employee employee);
    Employee updateEmployee(Employee employee);

    String deleteEmployee(Long id);

}
