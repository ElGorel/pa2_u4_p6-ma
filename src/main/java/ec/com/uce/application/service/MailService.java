package ec.com.uce.application.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MailService {


    public void enviarMail(String destino,String asunto, String cuerpo){
        
        System.out.println("ID" + Thread.currentThread().threadId());
        try {
            Thread.sleep(2000);
        } catch (InterruptedException ex) {
            System.getLogger(MailService.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

        System.out.println("se envia un mail a: " + destino);


    }





}
