package pe.edu.idat.api_consumidor.service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.concurrent.TimeUnit;

@Component
public class NoticationConsumer {
    @RabbitListener(queues = "idat-queue")
    public void notficarEmailCliente(String dniCliente){
        try {
            System.out.println("Mensaje Rabbitmq Recibido" + LocalDateTime.now());
            TimeUnit.SECONDS.sleep(10);
            System.out.println("Mensaje Enviado a su destino" +LocalDateTime.now() );
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
