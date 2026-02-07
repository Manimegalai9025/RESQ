package com.example.RESQ.models;

public class EligibilityResponse {
    private String eligible;

    // Constructor
    public EligibilityResponse() {}

    public EligibilityResponse(String eligible) {
        this.eligible = eligible;
    }

    // Getter
    public String getEligible() {
        return eligible;
    }

    // Setter
    public void setEligible(String eligible) {
        this.eligible = eligible;
    }
}