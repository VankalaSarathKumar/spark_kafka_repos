package com.cognizant.kafka.serializer;

import com.cognizant.kafka.domain.Customer;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.common.serialization.Serializer;

public class CustomerSerializer implements Serializer<Customer> {
    private ObjectMapper objectMapper = new ObjectMapper();
    @Override
    public byte[] serialize(String topic, Customer customer) {
        System.out.println("serializing customer with id " + customer.getCustId());
        byte[] array=null;
        try {
            array=objectMapper.writeValueAsBytes(customer);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return array;
    }
}