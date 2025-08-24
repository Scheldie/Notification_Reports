package com.example.notification.config;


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
import org.springframework.kafka.support.serializer.ErrorHandlingDeserializer;
import org.springframework.kafka.support.serializer.JsonDeserializer;

import java.util.HashMap;
import java.util.Map;

@Configuration
@EnableKafka
public class KafkaConfig {

    @Value("${spring.kafka.bootstrap-servers}")
    private String bootstrapServers;

    @Value("${kafka.partition.review.create}")
    private String reviewCreatePartition;

    @Value("${kafka.partition.review.update}")
    private String reviewUpdatePartition;

    @Value("${kafka.partition.review.delete}")
    private String reviewDeletePartition;

    @Value("${kafka.partition.report.create}")
    private String reportCreatePartition;

    @Value("${kafka.partition.report.update}")
    private String reportUpdatePartition;

    @Value("${kafka.partition.report.delete}")
    private String reportDeletePartition;

    @Bean
    public Map<String, String> kafkaPartitionMap() {
        Map<String, String> partitionMap = new HashMap<>();
        partitionMap.put("review-create", reviewCreatePartition);
        partitionMap.put("review-update", reviewUpdatePartition);
        partitionMap.put("review-delete", reviewDeletePartition);
        partitionMap.put("report-create", reportCreatePartition);
        partitionMap.put("report-update", reportUpdatePartition);
        partitionMap.put("report-delete", reportDeletePartition);
        return partitionMap;
    }

    @Bean
    public ConsumerFactory<String, String> consumerFactory() {
        Map<String, Object> props = new HashMap<>();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        props.put(ConsumerConfig.GROUP_ID_CONFIG, "notification-group");
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        return new DefaultKafkaConsumerFactory<>(props);
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, String> kafkaListenerContainerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, String> factory =
                new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(consumerFactory());
        return factory;
    }

    @Bean
    public Map<String, Object> consumerProps() {
        Map<String, Object> props = new HashMap<>();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        props.put(ConsumerConfig.GROUP_ID_CONFIG, "notification-group");
        props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");
        props.put(ConsumerConfig.ENABLE_AUTO_COMMIT_CONFIG, false);
        props.put(ConsumerConfig.MAX_POLL_RECORDS_CONFIG, 10);
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, ErrorHandlingDeserializer.class);
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, ErrorHandlingDeserializer.class);
        props.put(ErrorHandlingDeserializer.KEY_DESERIALIZER_CLASS, StringDeserializer.class);
        props.put(ErrorHandlingDeserializer.VALUE_DESERIALIZER_CLASS, JsonDeserializer.class);
        props.put(JsonDeserializer.TRUSTED_PACKAGES, "*");
        props.put(JsonDeserializer.USE_TYPE_INFO_HEADERS, false);
        props.put(JsonDeserializer.VALUE_DEFAULT_TYPE, "com.example.notification.dto.events.ReviewMessage");
        props.put(JsonDeserializer.TYPE_MAPPINGS,
                "reviewMessage:com.example.notification.dto.events.ReviewMessage, " +
                        "reportMessage:com.example.notification.dto.events.ReportMessage");

        return props;
    }

    @Bean
    public ConsumerFactory<String, ReviewMessage> reviewMessageConsumerFactory() {
        Map<String, Object> props = consumerProps();
        props.put(JsonDeserializer.VALUE_DEFAULT_TYPE, ReviewMessage.class);

        return new DefaultKafkaConsumerFactory<>(
                props,
                new StringDeserializer(),
                new JsonDeserializer<>(ReviewMessage.class)
        );
    }

    @Bean
    public ConsumerFactory<String, ReportMessage> reportMessageConsumerFactory() {
        Map<String, Object> props = consumerProps();
        props.put(JsonDeserializer.VALUE_DEFAULT_TYPE, ReportMessage.class);

        return new DefaultKafkaConsumerFactory<>(
                props,
                new StringDeserializer(),
                new JsonDeserializer<>(ReportMessage.class)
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

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, ReportMessage> reportMessageListenerContainerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, ReportMessage> factory =
                new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(reportMessageConsumerFactory());
        factory.setConcurrency(2);
        return factory;
    }

    @Bean
    public ConsumerFactory<String, String> stringConsumerFactory() {
        Map<String, Object> props = new HashMap<>();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        props.put(ConsumerConfig.GROUP_ID_CONFIG, "notification-group-debug");
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");

        return new DefaultKafkaConsumerFactory<>(props);
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, String> stringListenerContainerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, String> factory =
                new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(stringConsumerFactory());
        return factory;
    }
}

