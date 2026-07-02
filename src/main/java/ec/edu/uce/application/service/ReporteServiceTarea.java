package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Reporte;


public class ReporteServiceTarea implements Runnable {

    private ReporteService rs;

    private Reporte r;

    
    public ReporteServiceTarea(ReporteService rs, Reporte r) {
        this.rs = rs;
        this.r = r;
    }

    @Override
    public void run() {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo REPORTESERVICETAREA:" + nombreHilo);
        this.rs.guardarReporte(this.r);
    }

}
