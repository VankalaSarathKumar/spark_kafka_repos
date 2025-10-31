package com.cognizant.kafka.domain;

public class Customer {
private int custId;
private String name;
private String email;
public Customer(int custId, String name, String email) {
        super();
        this.custId = custId;
        this.name = name;
        this.email = email;
}
public Customer() {
        super();
}
public int getCustId() {
        return custId;
}
public void setCustId(int custId) {
        this.custId = custId;
}
public String getName() {
        return name;
}
public void setName(String name) {
        this.name = name;
}
public String getEmail() {
        return email;
}
public void setEmail(String email) {
        this.email = email;
}

}