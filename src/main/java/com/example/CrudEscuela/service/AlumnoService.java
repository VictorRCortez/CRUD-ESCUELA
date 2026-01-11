/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.CrudEscuela.service;

import com.example.CrudEscuela.entity.Alumno;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.CrudEscuela.repository.AlumnoRepository;

/**
 *
 * @author vrcortez
 */

@Service
public class AlumnoService {
 
    @Autowired
    AlumnoRepository alumnoRepository;
    
    public List<Alumno> getAlumnos(){
    return alumnoRepository.findAll();
}
    
    public Optional<Alumno> getAlumnos(Integer id){
        return alumnoRepository.findById(id);
    }
    
    public void saveOrUpdate(Alumno alumno){
        alumnoRepository.save(alumno);
    }
    
    public void delete(Integer id){
        alumnoRepository.deleteById(id);
    }
    
}
