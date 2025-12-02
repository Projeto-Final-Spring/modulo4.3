package br.com.modulo4.produtor;

import br.com.modulo4.produtor.event.EventoProducer;
import br.com.modulo4.produtor.entity.Mensagem;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;

@SpringBootApplication
public class ProdutorApplication implements CommandLineRunner {
    private final EventoProducer producer;

    public ProdutorApplication(EventoProducer producer) {
        this.producer = producer;
    }

    public static void main(String[] args) {
        SpringApplication.run(ProdutorApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        producer.enviar(new Mensagem("Mensagem criada"));
    }
}
