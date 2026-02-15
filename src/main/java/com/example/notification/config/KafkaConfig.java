package com.example.notification.config;


import com.example.notification.dto.events.NotificationMessage;
import com.example.notification.dto.events.RegistrationCompensateMessage;
import com.example.notification.dto.events.ReportMessage;
import com.example.notification.dto.events.ReviewMessage;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.support.serializer.JsonDeserializer;

import java.util.HashMap;
import java.util.Map;

@Configuration
@EnableKafka
public class KafkaConfig {

    @Value("${spring.kafka.bootstrap-servers}")
    private String bootstrapServers;

    // ------------------ NotificationMessage ------------------
    @Bean
    public Map<String, Object> notificationConsumerProps() {
        Map<String, Object> props = new HashMap<>();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        props.put(ConsumerConfig.GROUP_ID_CONFIG, "notification-group");
        props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");
        props.put(ConsumerConfig.ENABLE_AUTO_COMMIT_CONFIG, false);
        props.put(JsonDeserializer.VALUE_DEFAULT_TYPE, NotificationMessage.class);
        props.put(JsonDeserializer.TRUSTED_PACKAGES, "*");
        props.put(JsonDeserializer.USE_TYPE_INFO_HEADERS, false);
        return props;
    }

    @Bean
    public ConsumerFactory<String, NotificationMessage> notificationMessageConsumerFactory() {
        return new DefaultKafkaConsumerFactory<>(
                notificationConsumerProps(),
                new StringDeserializer(),
                new JsonDeserializer<>(NotificationMessage.class)
        );
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, NotificationMessage> notificationListenerContainerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, NotificationMessage> factory =
                new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(notificationMessageConsumerFactory());
        return factory;
    }

    // ------------------ ReviewMessage ------------------
    @Bean
    public Map<String, Object> reviewConsumerProps() {
        Map<String, Object> props = new HashMap<>();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        props.put(ConsumerConfig.GROUP_ID_CONFIG, "review-group");
        props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");
        props.put(JsonDeserializer.VALUE_DEFAULT_TYPE, ReviewMessage.class);
        props.put(JsonDeserializer.TRUSTED_PACKAGES, "*");
        props.put(JsonDeserializer.USE_TYPE_INFO_HEADERS, false);
        return props;
    }

    @Bean
    public ConsumerFactory<String, ReviewMessage> reviewMessageConsumerFactory() {
        return new DefaultKafkaConsumerFactory<>(
                reviewConsumerProps(),
                new StringDeserializer(),
                new JsonDeserializer<>(ReviewMessage.class)
        );
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, ReviewMessage> reviewMessageListenerContainerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, ReviewMessage> factory =
                new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(reviewMessageConsumerFactory());
        factory.setConcurrency(3);
        return factory;
    }

    // ------------------ ReportMessage ------------------
    @Bean
    public Map<String, Object> reportConsumerProps() {
        Map<String, Object> props = new HashMap<>();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        props.put(ConsumerConfig.GROUP_ID_CONFIG, "report-group");
        props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");
        props.put(JsonDeserializer.VALUE_DEFAULT_TYPE, ReportMessage.class);
        props.put(JsonDeserializer.TRUSTED_PACKAGES, "*");
        props.put(JsonDeserializer.USE_TYPE_INFO_HEADERS, false);
        return props;
    }

    @Bean
    public ConsumerFactory<String, ReportMessage> reportMessageConsumerFactory() {
        return new DefaultKafkaConsumerFactory<>(
                reportConsumerProps(),
                new StringDeserializer(),
                new JsonDeserializer<>(ReportMessage.class)
        );
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, ReportMessage> reportMessageListenerContainerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, ReportMessage> factory =
                new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(reportMessageConsumerFactory());
        factory.setConcurrency(2);
        return factory;
    }

    // ------------------ RegistrationCompensateMessage ------------------
    @Bean
    public Map<String, Object> registrationCompensateConsumerProps() {
        Map<String, Object> props = new HashMap<>();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        props.put(ConsumerConfig.GROUP_ID_CONFIG, "notification-compensate-group");
        props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");
        props.put(ConsumerConfig.ENABLE_AUTO_COMMIT_CONFIG, false);
        props.put(JsonDeserializer.VALUE_DEFAULT_TYPE, RegistrationCompensateMessage.class);
        props.put(JsonDeserializer.TRUSTED_PACKAGES, "*");
        props.put(JsonDeserializer.USE_TYPE_INFO_HEADERS, false);
        return props;
    }

    @Bean
    public ConsumerFactory<String, RegistrationCompensateMessage> registrationCompensateConsumerFactory() {
        return new DefaultKafkaConsumerFactory<>(
                registrationCompensateConsumerProps(),
                new StringDeserializer(),
                new JsonDeserializer<>(RegistrationCompensateMessage.class)
        );
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, RegistrationCompensateMessage> registrationCompensateListenerContainerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, RegistrationCompensateMessage> factory =new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(registrationCompensateConsumerFactory());
        return factory;
    }
}


