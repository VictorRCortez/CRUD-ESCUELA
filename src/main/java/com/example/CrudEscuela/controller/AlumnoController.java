/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.CrudEscuela.controller;

import com.example.CrudEscuela.entity.Alumno;
import com.example.CrudEscuela.service.AlumnoService;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author vrcortez
 */
//anotacion 
@CrossOrigin(origins = "http://127.0.0.1:8081")
@RestController()
@RequestMapping(path = "api/alumnos")

public class AlumnoController {

    @Autowired
    private AlumnoService alumnoService;

    @GetMapping
    public List<Alumno> getAll() {
        return alumnoService.getAlumnos();
    }

    @GetMapping("/{id}")
    public Optional<Alumno> getByAlumno(@PathVariable("id") Integer id) {
        return alumnoService.getAlumnos(id);
    }

    @PostMapping
    public void saveUpdate(@RequestBody Alumno alumno) {
        alumnoService.saveOrUpdate(alumno);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Integer id) {
        alumnoService.delete(id);
    }

}
