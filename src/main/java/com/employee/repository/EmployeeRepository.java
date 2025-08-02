package com.employee.repository; // Paquete donde se encuentra esta interfaz

// Importaciones necesarias para trabajar con JPA y Spring Data
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.employee.entity.Employee; // Importamos la entidad Employee

// Indicamos que esta interfaz es un componente tipo repositorio
@Repository
public interface EmployeeRepository extends CrudRepository<Employee, Long> {
    // Heredamos todos los métodos CRUD: save, findById, findAll, deleteById, etc.
    // <Employee, Long> significa que trabajamos con la entidad Employee y su ID es tipo Long
}
