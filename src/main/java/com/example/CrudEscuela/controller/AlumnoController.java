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
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
//anotacion controlador de API
@RestController()
//Define la ruta
@RequestMapping(path = "/api/alumnos")

public class AlumnoController {

    //Inyeccion  de dependencias
    @Autowired
    //Intancia del alumnoService 
    private AlumnoService alumnoService;

    //Anotacion para exponer el servivio y retornar
    @GetMapping
    public List<Alumno> getAll() {
        return alumnoService.getAlumnos();
    }

    //Anotacion para exponer el servicio y retornar un alumno por id
    @GetMapping("/{id}")
    public Optional<Alumno> getByAlumno(@PathVariable("id") Integer id) {
        return alumnoService.getAlumnos(id);
    }

    //Anotacion para exponer el servicio y  para recibir y crear nuevo datos 
    @PostMapping
    public ResponseEntity<String> saveUpdate(@RequestBody Alumno alumno) {
        alumnoService.saveOrUpdate(alumno);
        return new ResponseEntity<>("Alumno guardado correctamente", HttpStatus.CREATED);
    }

    //Anotacion para exponer el servicio y eliminar un alumno por el id 
    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Integer id) {
        alumnoService.delete(id);
    }

}
