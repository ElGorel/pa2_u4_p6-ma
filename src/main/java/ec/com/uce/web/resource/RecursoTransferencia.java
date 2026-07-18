package ec.com.uce.web.resource;

import ec.com.uce.application.service.TransferenciaService;
import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;


@Path("/transferencia")
public class RecursoTransferencia {


    @Inject
    private TransferenciaService transferenciaService;

    @POST
    public String realizarTransferenciaReactiva(TransferenciaResource transferencia){
        
        
        return this.transferenciaService.realizarTransferencia(transferencia.getCuantaOrigen(), transferencia.getCuentaDestino(), transferencia.getMonto());
    }


    
}
