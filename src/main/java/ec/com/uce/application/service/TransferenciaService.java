package ec.com.uce.application.service;

import java.math.BigDecimal;

import ec.com.uce.application.service.interceptors.MedirTiempo;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class TransferenciaService {

    @Inject
    private CuentaBancariaService bancariaService;
    @Inject
    private MailService mailService;
    @Inject
    private AuditoriaService auditoriaService;


    @MedirTiempo
    public String realizarTransferencia(String cuentaOrigen,String cuentaDestino,BigDecimal monto){
        
        //imprimir el Id del Hilo 
        System.out.println("ID" + Thread.currentThread().threadId());


        BigDecimal saldoDestino = this.bancariaService.agregaMonto(cuentaDestino, monto);

        BigDecimal saldoOrigen = this.bancariaService.restaMonto(cuentaDestino, monto);


        
        this.mailService.enviarMail("maandradeq@gmail.com", "asunto", "Cuerpo");
        this.auditoriaService.guardar("Auditoria");
        String mensaje = "Se realizo con exito, su saldo destino es: "+ saldoDestino + "su saldo origen es : " + saldoOrigen;

        return mensaje;


    }

    @MedirTiempo
    public String realizarTransferenciaReactiva(String cuentaOrigen,String cuentaDestino,BigDecimal monto){
        
        //imprimir el Id del Hilo 
        System.out.println("ID" + Thread.currentThread().threadId());


        Uni<BigDecimal> saldoDestino = this.bancariaService.agregaMontoPromesa(cuentaDestino, monto);

        Uni<BigDecimal> saldoOrigen = this.bancariaService.restaMontoPromesa(cuentaDestino, monto);


        
        this.mailService.enviarMail("maandradeq@gmail.com", "asunto", "Cuerpo");
        this.auditoriaService.guardar("Auditoria");


      String mensajeFinal = Uni.combine().all().unis(saldoDestino,saldoOrigen).asTuple().map(resul -> {

            String mensaje = "Se realizo con exito, su saldo destino es: "+ resul.getItem1() + "su saldo origen es : " + resul.getItem2() ;
            System.out.println(mensaje);
            return mensaje;
        }).toString();

       

        

        return "Finalizado";


    }






}
