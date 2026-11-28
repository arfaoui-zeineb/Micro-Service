package com.awd.candidat.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Atelier RabbitMQ : declaration de la queue jobQueue (cote consumer).
 */
@Configuration
public class RabbitMQConfig {

    public static final String JOB_QUEUE = "jobQueue";

    @Bean
    public Queue jobQueue() {
        // true = queue durable : sa definition survit au redemarrage du broker
        return new Queue(JOB_QUEUE, true);
    }
}
