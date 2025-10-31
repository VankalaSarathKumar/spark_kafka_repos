package com.cognizant.kafka.sender;
import com.cognizant.kafka.domain.Customer;
import com.cognizant.kafka.serializer.CustomerSerializer;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringSerializer;

import java.util.Properties;

public class CustomerSender {
    public static void main(String[] args) {
        Properties props = new Properties();
        props.put("bootstrap.servers", "localhost:9092");
        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, CustomerSerializer.class);
        KafkaProducer<String, Customer> producer = new KafkaProducer<>(props);
        String topic="cust-topic";
        for (int i = 1001; i <= 1010; i++) {
            Customer customer=new Customer(i,"New-Customer"+i,"new@gmail.com");
            ProducerRecord<String, Customer> record = new ProducerRecord<>(topic,"new",
                    customer);
            producer.send(record);
        }
        for (int i = 2001; i <= 2010; i++) {
            Customer customer=new Customer(i,"existing-customer"+i,"existing@gmail.com");
            ProducerRecord<String, Customer> record = new ProducerRecord<>(topic,"existing",
                    customer);
            producer.send(record);
        }

        for (int i = 3001; i <= 3010; i++) {
            Customer customer=new Customer(i,"permanent-customer"+i,"permanent@gmail.com");
            ProducerRecord<String, Customer> record = new ProducerRecord<>(topic,"permanent",
                    customer);
            producer.send(record);
        }
        producer.close();
        System.out.println("Messages sent");

    }
}
