# Producer
## config/

ConfiguracaoKafka.java
Guarda toda a configuração do Kafka para produxir mensagens.
Define o KafkaTemplate, serializadores e propriedades gerais do produtor.

## entity/

Mensagem.java
Representa o objeto que será enviado para o Kafka.

## event/

EventoProducer.java
Classe responsável por enviar a mensagem para o Kafka.
Ela recebe uma Mensagem e envia para o tópico configurado no application.properties.