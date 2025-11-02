package com.pblgllgs.kafka;
/*
 *
 * @author pblgl
 * Created on 22-11-2023
 *
 */

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer {

    private static final Logger LOGGER = LoggerFactory.getLogger(KafkaConsumer.class);

    @KafkaListener(topics = "my-topic",groupId = "pblgllgs")
    public void consumeMessage(String message){
        LOGGER.info("Message received --> "+ message);
    }
}
