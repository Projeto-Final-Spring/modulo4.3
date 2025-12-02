package br.com.modulo4.produtor.event;

import br.com.modulo4.produtor.entity.Mensagem;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.kafka.core.KafkaTemplate;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

@Component
public class EventoProducer {
    private final KafkaTemplate<String, Mensagem> template;
    private final String topico;

    public EventoProducer(KafkaTemplate<String, Mensagem> template, @Value("${spring.kafka.topico.modulo4}") String topico) {
        this.topico = topico;
        this.template = template;
    }

    public void enviar(Mensagem person) throws ExecutionException, InterruptedException, TimeoutException {
        template.send(topico, UUID.randomUUID().toString(), person).get(5000, TimeUnit.MILLISECONDS);
    }
}
