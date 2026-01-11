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
public interface AlumnoRepository  extends JpaRepository <Alumno, Integer > { 
    
}
