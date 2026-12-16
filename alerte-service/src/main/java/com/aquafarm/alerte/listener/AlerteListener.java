package com.aquafarm.alerte.listener;

import com.aquafarm.alerte.config.RabbitConfig;
import com.aquafarm.alerte.event.AlerteEvent;
import com.aquafarm.alerte.service.IServiceAlerte;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

// Consommateur : appelé automatiquement à chaque message reçu dans la queue
@Component
@RequiredArgsConstructor
public class AlerteListener {

    private final IServiceAlerte serviceAlerte;

    @RabbitListener(queues = RabbitConfig.ALERTE_QUEUE)
    public void recevoirAlerte(AlerteEvent event) {
        serviceAlerte.creerAlerte(event);
    }
}
