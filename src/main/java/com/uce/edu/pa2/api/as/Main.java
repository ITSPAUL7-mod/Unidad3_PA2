package com.uce.edu.pa2.api.as;


import java.time.LocalDate;

import com.uce.edu.pa2.api.as.application.service.EstudianteService;
import com.uce.edu.pa2.api.as.domain.model.Estudiante;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private EstudianteService estudianteService;

        

        @Override
        public int run(String... args) throws Exception {

            Estudiante e = new Estudiante();
            e.setNombre("Pedro");
            e.setApellido("Aguas");
            e.setGenero("M");
            e.setFechaNacimiento(LocalDate.now());

            //Metodo para guardarq
            //this.estudianteService.guardar(e);

            this.estudianteService.buscarPorId(1);

            return 0;
        }
    }
}