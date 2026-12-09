package com.entity;

import java.time.LocalDate;

public class LearnerCourse {
private Learner learner;
 public  LearnerCourse(){

 }
    public LearnerCourse(Learner learner, Course course, LocalDate dateOfEnroll, double amountPaid, String coupon, double discount) {
        this.learner = learner;
        this.course = course;
        this.dateOfEnroll = dateOfEnroll;
        this.amountPaid = amountPaid;
        this.coupon = coupon;
        this.discount = discount;
    }

    private Course course;
private LocalDate dateOfEnroll;
private double amountPaid;
private String coupon;
private double discount;

    public Learner getLearner() {
        return learner;
    }

    public void setLearner(Learner learner) {
        this.learner = learner;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public LocalDate getDateOfEnroll() {
        return dateOfEnroll;
    }

    public void setDateOfEnroll(LocalDate dateOfEnroll) {
        this.dateOfEnroll = dateOfEnroll;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(double amountPaid) {
        this.amountPaid = amountPaid;
    }

    public String getCoupon() {
        return coupon;
    }

    public void setCoupon(String coupon) {
        this.coupon = coupon;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }
}



