package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Factura;
import ec.edu.uce.infraestructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class FacturaService {

    @Inject
    private FacturaRepositoryImpl fr;
    public void guardar(Factura factura){

        factura.persist();

    }

    public Factura buscarPorId(Integer id){

        return Factura.findById(id);
    }

}
