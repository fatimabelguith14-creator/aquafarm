package com.aquafarm.alerte.config;

import com.aquafarm.alerte.event.AlerteEvent;
import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.DefaultClassMapper;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

// Configuration RabbitMQ côté consommateur.
// L'exchange, la queue et la liaison sont déclarés des deux côtés : RabbitMQ ne les crée
// qu'une fois, et aucun message n'est perdu si l'autre service n'a jamais démarré.
@Configuration
public class RabbitConfig {

    public static final String MESURES_EXCHANGE = "mesures.exchange";
    public static final String ALERTE_QUEUE = "alerte.creee.queue";
    public static final String ROUTING_KEY_ALERTE = "alerte.creee";

    // Reçoit les messages du producteur et les route
    @Bean
    public TopicExchange mesuresExchange() {
        return new TopicExchange(MESURES_EXCHANGE);
    }

    // Stocke les messages ; durable = conservée si RabbitMQ redémarre
    @Bean
    public Queue alerteQueue() {
        return QueueBuilder.durable(ALERTE_QUEUE).build();
    }

    // Règle de routage entre l'exchange et la queue
    @Bean
    public Binding alerteBinding(Queue alerteQueue, TopicExchange mesuresExchange) {
        return BindingBuilder.bind(alerteQueue).to(mesuresExchange).with(ROUTING_KEY_ALERTE);
    }

    // Convertit le JSON reçu en AlerteEvent : la classe du producteur
    // est associée à la classe équivalente de ce service
    @Bean
    public MessageConverter jsonMessageConverter() {
        JacksonJsonMessageConverter converter = new JacksonJsonMessageConverter();
        DefaultClassMapper classMapper = new DefaultClassMapper();
        classMapper.setTrustedPackages("com.aquafarm.mesure.event");
        classMapper.setIdClassMapping(
                Map.of("com.aquafarm.mesure.event.AlerteEvent", AlerteEvent.class));
        converter.setClassMapper(classMapper);
        return converter;
    }
}
