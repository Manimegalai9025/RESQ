package com.example.RESQ;

public class BloodRequest {
    private String hospitalName;
    private String bloodNeeded;
    private String location;
    private String contact;
    private String urgency;
    private long date;

    // Constructor
    public BloodRequest(String hospitalName, String bloodNeeded, String location,
                        String contact, String urgency, long date) {
        this.hospitalName = hospitalName;
        this.bloodNeeded = bloodNeeded;
        this.location = location;
        this.contact = contact;
        this.urgency = urgency;
        this.date = date;
    }

    // Getters
    public String getHospitalName() { return hospitalName; }
    public String getBloodNeeded() { return bloodNeeded; }
    public String getLocation() { return location; }
    public String getContact() { return contact; }
    public String getUrgency() { return urgency; }
    public long getDate() { return date; }

    // Setters
    public void setHospitalName(String hospitalName) { this.hospitalName = hospitalName; }
    public void setBloodNeeded(String bloodNeeded) { this.bloodNeeded = bloodNeeded; }
    public void setLocation(String location) { this.location = location; }
    public void setContact(String contact) { this.contact = contact; }
    public void setUrgency(String urgency) { this.urgency = urgency; }
    public void setDate(long date) { this.date = date; }

    @Override
    public String toString() {
        return hospitalName + " - " + bloodNeeded + " (" + urgency + ")";
    }
}