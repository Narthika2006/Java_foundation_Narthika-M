package com.entity;

public class Contact {
    private long id;
    private String primaryEmail;
    private String primaryContact;
    public Contact(){

    }
    public Contact(long id, String primaryEmail, String primaryContact) {
        this.id = id;
        this.primaryEmail = primaryEmail;
        this.primaryContact = primaryContact;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getPrimaryEmail() {
        return primaryEmail;
    }

    public void setPrimaryEmail(String primaryEmail) {
        this.primaryEmail = primaryEmail;
    }

    public String getPrimaryContact() {
        return primaryContact;
    }

    public void setPrimaryContact(String primaryContact) {
        this.primaryContact = primaryContact;
    }
}
