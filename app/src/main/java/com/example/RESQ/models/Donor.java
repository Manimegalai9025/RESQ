package com.example.RESQ.models;

public class Donor {
    private int age;
    private int gender; // 0 = Female, 1 = Male
    private String blood_group;
    private int medical_conditions; // 0 = No, 1 = Yes
    private int months_since_last_donation;
    private double weight;
    private String city;
    private double latitude;
    private double longitude;

    // Constructor
    public Donor(int age, int gender, String blood_group, int medical_conditions,
                 int months_since_last_donation, double weight, String city,
                 double latitude, double longitude) {
        this.age = age;
        this.gender = gender;
        this.blood_group = blood_group;
        this.medical_conditions = medical_conditions;
        this.months_since_last_donation = months_since_last_donation;
        this.weight = weight;
        this.city = city;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    // Getters
    public int getAge() { return age; }
    public int getGender() { return gender; }
    public String getBlood_group() { return blood_group; }
    public int getMedical_conditions() { return medical_conditions; }
    public int getMonths_since_last_donation() { return months_since_last_donation; }
    public double getWeight() { return weight; }
    public String getCity() { return city; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }

    // Setters
    public void setAge(int age) { this.age = age; }
    public void setGender(int gender) { this.gender = gender; }
    public void setBlood_group(String blood_group) { this.blood_group = blood_group; }
    public void setMedical_conditions(int medical_conditions) { this.medical_conditions = medical_conditions; }
    public void setMonths_since_last_donation(int months) { this.months_since_last_donation = months; }
    public void setWeight(double weight) { this.weight = weight; }
    public void setCity(String city) { this.city = city; }
    public void setLatitude(double latitude) { this.latitude = latitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
}