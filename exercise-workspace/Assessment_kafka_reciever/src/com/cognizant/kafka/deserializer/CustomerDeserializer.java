package com.cognizant.kafka.deserializer;

import com.cognizant.kafka.domain.Customer;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.common.serialization.Deserializer;

import java.io.IOException;

public class CustomerDeserializer implements Deserializer<Customer> {
    private ObjectMapper mapper = new ObjectMapper();
    @Override
    public Customer deserialize(String topic, byte[] bytes) {
        Customer customer = null;
        try {
            customer = mapper.readValue(bytes, Customer.class);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return customer;

    }
}
