package com.entity;

public class Instructor {
    private long id;
    private String name;
    private double salary;
    private User user;
    private Contact contact;
    private Address address;
public  Instructor(){

}
    public Instructor(Contact contact, long id, String name, double salary, User user, Address address) {
        this.contact = contact;
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.user = user;
        this.address = address;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Contact getContact() {
        return contact;
    }

    public void setContact(Contact contact) {
        this.contact = contact;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }
}
