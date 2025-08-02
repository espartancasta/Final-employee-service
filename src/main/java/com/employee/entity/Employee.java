package com.employee.entity; // Paquete donde se encuentra esta clase (estructura del proyecto)

// Importaciones necesarias para JPA (Java Persistence API)
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// Esta clase representa una entidad (tabla) en la base de datos
@Entity // Marca esta clase como una entidad JPA
@Table(name = "Employee") // Especifica el nombre de la tabla en la base de datos
public class Employee {

    @Id // Marca este campo como la clave primaria de la tabla
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Indica que el valor del ID será generado automáticamente por la base de datos
    private Long id; // Identificador único del empleado

    private String name; // Nombre del empleado
    private String email; // Correo electrónico del empleado
    private Integer salary; // Salario del empleado

    // Constructor vacío (necesario para que Spring Boot cree instancias automáticamente)
    public Employee() {
    }

    // Constructor con todos los atributos (puede usarse para crear objetos fácilmente)
    public Employee(Long id, String name, String email, Integer salary) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.salary = salary;
    }

    // Métodos Getters y Setters para acceder y modificar los atributos

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getSalary() {
        return salary;
    }

    public void setSalary(Integer salary) {
        this.salary = salary;
    }
}
