package https.github.com.GabrielPCdS.GabrielPCdS.arquiteturaspring.todos;

import org.springframework.stereotype.Component;

@Component
public class MailSender {

    public void  enviar(String mensagem){
        System.out.println("Enviar email: " + mensagem);
    }

}
