package com.awd.candidat.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Communication asynchrone (RabbitMQ) : declaration de la queue jobQueue (cote consumer).
 * Tracabilite : voir README_PROSIT.md > « Communication asynchrone ».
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
