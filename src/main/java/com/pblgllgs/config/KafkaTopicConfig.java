package com.pblgllgs.config;
/*
 *
 * @author pblgl
 * Created on 22-11-2023
 *
 */

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    @Value("${topic.my-topic}")
    private String topic;

    @Value("${topic.my-topic-json}")
    private String topicJson;

    @Bean
    public NewTopic topic(){
        return TopicBuilder.name(topic)
                .build();
    }

    @Bean
    public NewTopic topicJson(){
        return TopicBuilder.name(topicJson)
                .build();
    }
}
