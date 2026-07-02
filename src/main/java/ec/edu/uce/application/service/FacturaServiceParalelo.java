package ec.edu.uce.application.service;

import java.time.LocalDate;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import ec.edu.uce.domain.model.Factura;
import ec.edu.uce.domain.model.Mail;
import ec.edu.uce.domain.model.Reporte;
import ec.edu.uce.infraestructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
//La clase que hace el llamado a la Orquesta
public class FacturaServiceParalelo {

    @Inject
    private FacturaRepositoryImpl fri;

    @Inject
    private ReporteService rs;

    @Inject
    private MailService ms;

    @MedirTiempo
    public void guardar(Factura factura) throws InterruptedException {

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo FACTURASERVICEPARALELA:" + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());

        this.fri.persist(factura);

        ExecutorService exs = Executors.newFixedThreadPool(2);

        //Clase Orquesta
        Reporte r = new Reporte();
        r.setTitulo("Reporte sobre la Factura");
        r.setFormato("PDF");
        r.setDescripcion("El siguiente reporte se da sobre xxxxxx");
        r.setFecha(LocalDate.now());
        ReporteServiceTarea rst = new ReporteServiceTarea(rs, r);
        exs.submit(rst);
        //dispara el hilo
        //exs.submit(rst);
        //this.rs.guardarReporte(r);

        Mail m = new Mail();
        m.setAsunto("Factura");
        m.setDestinatario("psaguas@uce.edu.es");
        m.setFechaenvio(LocalDate.now());
        MailServiceTarea mst = new MailServiceTarea(ms, m);
        exs.submit(mst);

        //exs.submit(mst);
        //this.ms.guardarMail(m);

        //Cerramos el proceso de ejecucion de que no se va a enviar mas tareas
        exs.shutdown();
        Thread.sleep(10000);


    }
}
