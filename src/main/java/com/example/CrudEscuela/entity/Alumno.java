/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.CrudEscuela.entity;

import jakarta.persistence.*;

/**
 *
 * @author vrcortez
 */
//Anotacion para decir esta clase es un tabla
@Entity

//Anotacion para crear la table alumnos
@Table(name = "alumnos")
public class Alumno {

    //Define el id unico y autocremental
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    //Define el nombre
    //Anotacion para definir las reglas y restricciones a la columna nombre
    @Column(nullable = false, length = 100)
    private String nombre;
    
    //Define el apellido 
    //Anotacion para definir las reglas y restricciones a la columna apellido
    @Column(nullable = false, length = 100)
    private String apellido;

    //Define el telefono
    //Anotacion para definir las reglas y restricciones a la columna telefono
    @Column(nullable = false, unique= true, length = 8)
    private String telefono;

    //Define la direccion
    //Anotacion para definir las reglas y restricciones a la columna direccion
    @Column(nullable = false, length = 100)
    private String direccion;

    // getters y setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

}
