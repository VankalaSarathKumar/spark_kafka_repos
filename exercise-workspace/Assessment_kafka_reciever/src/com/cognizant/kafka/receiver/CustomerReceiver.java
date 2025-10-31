package com.cognizant.kafka.receiver;
import com.cognizant.kafka.deserializer.CustomerDeserializer;
import com.cognizant.kafka.domain.Customer;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.common.serialization.StringDeserializer;

import java.time.Duration;
import java.util.Collections;
import java.util.List;
import java.util.Properties;

public class CustomerReceiver {
    public static void main(String[] args) {
        Properties props = new Properties();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, CustomerDeserializer.class);
        props.put(ConsumerConfig.GROUP_ID_CONFIG, "cust-group-1");
        props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");

        KafkaConsumer<String, Customer> consumer = new KafkaConsumer<>(props);
        List<String> topics= Collections.singletonList("cust-topic");
        consumer.subscribe(topics);
        while (true) {
            ConsumerRecords<String, Customer> records = consumer.poll(Duration.ofSeconds(20));
            records.forEach(record -> {
                System.out.println("Key: " + record.key() + ", Partition: " + record.partition() );
                System.out.println("value:");
                Customer cus = record.value();
                System.out.println("id:"+cus.getCustId()+"\tname:"+cus.getName()+"\tdesignation:"+cus.getEmail());
            });
        }
        
    }
}