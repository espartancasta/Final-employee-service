package com.employee.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import com.employee.entity.Employee;
import com.employee.repository.EmployeeRepository;

@Service // Indica que esta clase es un componente de servicio de Spring
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired // Inyecta automáticamente el repositorio de empleados
    private EmployeeRepository employeeRepository;

    @Override
    public List<Employee> fetchAllEmployees() {
        // Retorna todos los empleados desde la base de datos
        return (List<Employee>) employeeRepository.findAll();
    }

    @Override
    public Employee findById(Long id) {
        // Busca un empleado por su ID y retorna el resultado
        return employeeRepository.findById(id).get();
    }

    @Override
    public Employee createEmployee(Employee employee) {
        // Guarda un nuevo empleado o actualiza uno existente
        return employeeRepository.save(employee);
    }

    @Override
    public Employee updateEmployee(Employee employee) {
        // Busca al empleado actual por ID
        Employee empObj = employeeRepository.findById(employee.getId()).get();

        // Si existe, actualiza sus campos
        if (empObj != null) {
            empObj.setEmail(employee.getEmail());
            empObj.setName(employee.getName());
            empObj.setSalary(employee.getSalary());
        }

        // Guarda los cambios en la base de datos
        return employeeRepository.save(empObj);
    }

    @Override
    public String deleteEmployee(Long id) {
        // Busca el empleado por ID
        Employee empObj = employeeRepository.findById(id).get();
        String deleteMsg = null;

        // Si existe, elimínalo
        if (empObj != null) {
            employeeRepository.delete(empObj);
            deleteMsg = "Employee Deleted Successfully for id: " + id;
        }

        return deleteMsg;
    }
}
