package ec.com.uce.web.resource;

import java.util.List;

import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Reporte;
import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;



//como esto es una aplicacion web debo especificarle una ruta para acceder a reportes
@Path("/reporte")
public class ReporteResource {
    @Inject
    public ReporteService reporteService;
   
   
    @Path("/porId/{id}")
    @GET
    public Reporte buscarPorId(@PathParam("id") Integer id){
        return this.reporteService.buscarporId(id);
    }

    @Path("/todos")   
    @GET
    public List<Reporte> buscarTodos(){
        return this.reporteService.buscartodos();
    }

    @Path("/guardar")
    @POST
    public void guardar(Reporte reporte){
        this.reporteService.guardar(reporte);
    }

    @Path("/actualizar/{id}")
    @PUT
    public void actualizar(Reporte reporte, @PathParam("id") Integer id){
        this.reporteService.actualizar(reporte, id);
    }

    @Path("/eliminar/{id}")
    @DELETE
    public void eliminar(@PathParam("id") Integer id){
        this.reporteService.eliminar(id);
    }

}
