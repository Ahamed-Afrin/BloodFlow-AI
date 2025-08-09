package net.blood.jsp.jdbc.model;

public class NgoPerformanceDTO {
    private String name;
    private Double trustScore;
    private String city;
    private String verificationStatus;

    // Constructor
    public NgoPerformanceDTO(String name, Double trustScore, String city, String verificationStatus) {
        this.name = name;
        this.trustScore = trustScore;
        this.city = city;
        this.verificationStatus = verificationStatus;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getTrustScore() {
        return trustScore;
    }

    public void setTrustScore(Double trustScore) {
        this.trustScore = trustScore;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getVerificationStatus() {
        return verificationStatus;
    }

    public void setVerificationStatus(String verificationStatus) {
        this.verificationStatus = verificationStatus;
    }
}
