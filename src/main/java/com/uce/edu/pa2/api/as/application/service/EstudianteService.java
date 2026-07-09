package com.uce.edu.pa2.api.as.application.service;


import com.uce.edu.pa2.api.as.domain.model.Estudiante;
import com.uce.edu.pa2.api.as.domain.repository.EstudianteRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

//Aqui programamos toda la logica de negocio 
@ApplicationScoped
public class EstudianteService {

    @Inject

    private EstudianteRepository estudianteRepository;
    @Archivo
    public void guardar(Estudiante estudiante){
        this.estudianteRepository.crear(estudiante);

    }
    @Auditar
    public void eliminar(Integer id){
        this.estudianteRepository.eliminar(id);;

    }
    @Auditar
    public Estudiante buscarPorId(Integer id){
        return this.estudianteRepository.seleccionarPorId(id);

    }
    @Auditar
    public void actualizar(Estudiante estudiante){
        this.estudianteRepository.actualizar(estudiante);

    }
}