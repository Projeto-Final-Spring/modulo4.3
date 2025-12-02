package br.com.modulo4.produtor.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;

@Configuration
public class ConfiguracaoKafka {
    @Bean
    public NewTopic novoTopico(@Value("${spring.kafka.topico.modulo4}") String nome, @Value("${spring.kafka.particoes}") int numParticao, @Value("${spring.kafka.replicas}") short replicas) {
        return new NewTopic(nome, numParticao, replicas);
    }
}