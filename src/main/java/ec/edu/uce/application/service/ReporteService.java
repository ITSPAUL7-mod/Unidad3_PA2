package ec.edu.uce.application.service;

import java.util.List;

import ec.edu.uce.application.service.Interceptors.MedirTiempo;
import ec.edu.uce.domain.model.Reporte;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ReporteService {

    @MedirTiempo
    public void guardarReporte(Reporte reporte) throws InterruptedException {

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo REPORTESERVICE:" + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());

        reporte.persist();

    }

    @Auditar
    public void guardarListadeReporteParalela(List<Reporte> lista) throws InterruptedException{
        
        
        lista.parallelStream().forEach(rep ->{
            //Aqui programo toda la logica que quiero que se aplique a cada item de la lista
            try {
                this.guardarReporte(rep);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

    }

    @Auditar
    public void guardarListadeReporte(List<Reporte> lista) throws InterruptedException{
        
        
        for(Reporte p: lista){
            this.guardarReporte(p);
        }

    }

    public Reporte buscarReporteporId(Integer id) {

        return Reporte.findById(id);

    }

}