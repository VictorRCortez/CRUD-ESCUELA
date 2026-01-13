/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.CrudEscuela.repository;

import com.example.CrudEscuela.entity.Alumno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author vrcortez
 */

@Repository

//Es donde crea el objeto AlumnoRepository que ya sepa como save, find, edit, delete alumonos en la db, sin escribir in linea de sql como INSERT INTO .. 
//extens JpaRepositoy , aqui es donde ocurre la magia, los metodos de save(), find() ... delete()
//Entidad Alumno
//Intger - id llave primaria de la tabla alumno 
public interface AlumnoRepository  extends JpaRepository <Alumno, Integer > { 
    
}
