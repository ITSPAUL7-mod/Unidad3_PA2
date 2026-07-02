package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Mail;
import jakarta.inject.Inject;

//implemenmta de la interfaz runnable
public class MailServiceTarea implements Runnable{

    private MailService ms;

    private Mail mail;
    
    public MailServiceTarea(MailService ms, Mail m){
        this.ms = ms;
        this.mail = m;
    }

    //este metodo run va a ejecutar un hilo especifico
    @Override
    public void run() {

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo MAILSERVICETAREA:" + nombreHilo);
        this.ms.guardarMail(this.mail);
        

    }

}
