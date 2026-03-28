package com.cg.entity;

import jakarta.persistence.*;

@Entity
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String applicantName;
    private double loanAmount;
    private String status;

    public Loan() {
    	
    }

    public Loan(Integer id, String applicantName, double loanAmount, String status) {
        this.id = id;
        this.applicantName = applicantName;
        this.loanAmount = loanAmount;
        this.status = status;
    }

    // Getters & Setters
    public Integer getId() {
    	return id; 
    	}
    public void setId(Integer id) {
    	this.id = id; 
    	}

    public String getApplicantName() {
    	
    	return applicantName; }
    public void setApplicantName(String applicantName) {
    	this.applicantName = applicantName; 
    	}

    public double getLoanAmount() {
    	return loanAmount;
    	}
    public void setLoanAmount(double loanAmount) {
    	this.loanAmount = loanAmount;
    	}

    public String getStatus() { 
    	return status; 
    	}
    public void setStatus(String status) { 
    	this.status = status; 
    	}
}
