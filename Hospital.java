package net.blood.jsp.jdbc.model;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "hospital")
public class Hospital {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "hospital_id")
    private int hospitalId;
    
    @Column(name = "name", nullable = false, length = 100)
    private String name;
    
    @Column(name = "location", nullable = false, length = 200)
    private String location;
    
    @Column(name = "district", nullable = false, length = 50)
    private String district;
    
    @Column(name = "state", nullable = false, length = 50)
    private String state;
    
    @Column(name = "contact_number", length = 15)
    private String contactNumber;
    
    @Column(name = "email", unique = true, nullable = false, length = 100)
    private String email;
    
    @Column(name = "password", nullable = false)
    private String password;
    
    @Column(name = "license_number", unique = true, nullable = false, length = 50)
    private String licenseNumber;
    
    @Column(name = "trust_score", columnDefinition = "DECIMAL(3,1) DEFAULT 5.0")
    private double trustScore = 5.0;
    
    @Column(name = "capacity", nullable = false)
    private int capacity;
    
    @Column(name = "hospital_type", length = 30)
    private String hospitalType; // Government, Private, NGO
    
    @Column(name = "blood_bank_available", columnDefinition = "BOOLEAN DEFAULT false")
    private boolean bloodBankAvailable = false;
    
    @Column(name = "latitude")
    private double latitude;
    
    @Column(name = "longitude")
    private double longitude;
    
    @Column(name = "registration_date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date registrationDate;
    
    @Column(name = "status", length = 20, columnDefinition = "VARCHAR(20) DEFAULT 'PENDING'")
    private String status = "PENDING"; // PENDING, APPROVED, REJECTED, SUSPENDED
    
    @Column(name = "admin_verified", columnDefinition = "BOOLEAN DEFAULT false")
    private boolean adminVerified = false;

    // Default Constructor
    public Hospital() {
        this.registrationDate = new Date();
    }

    // Parameterized Constructor
    public Hospital(String name, String location, String district, String state, 
                   String contactNumber, String email, String password, 
                   String licenseNumber, int capacity, String hospitalType) {
        this.name = name;
        this.location = location;
        this.district = district;
        this.state = state;
        this.contactNumber = contactNumber;
        this.email = email;
        this.password = password;
        this.licenseNumber = licenseNumber;
        this.capacity = capacity;
        this.hospitalType = hospitalType;
        this.registrationDate = new Date();
    }

    // Getters and Setters
    public int getHospitalId() {
        return hospitalId;
    }

    public void setHospitalId(int hospitalId) {
        this.hospitalId = hospitalId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public double getTrustScore() {
        return trustScore;
    }

    public void setTrustScore(double trustScore) {
        this.trustScore = trustScore;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getHospitalType() {
        return hospitalType;
    }

    public void setHospitalType(String hospitalType) {
        this.hospitalType = hospitalType;
    }

    public boolean isBloodBankAvailable() {
        return bloodBankAvailable;
    }

    public void setBloodBankAvailable(boolean bloodBankAvailable) {
        this.bloodBankAvailable = bloodBankAvailable;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public Date getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(Date registrationDate) {
        this.registrationDate = registrationDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isAdminVerified() {
        return adminVerified;
    }

    public void setAdminVerified(boolean adminVerified) {
        this.adminVerified = adminVerified;
    }

    @Override
    public String toString() {
        return "Hospital{" +
                "hospitalId=" + hospitalId +
                ", name='" + name + '\'' +
                ", location='" + location + '\'' +
                ", district='" + district + '\'' +
                ", state='" + state + '\'' +
                ", email='" + email + '\'' +
                ", trustScore=" + trustScore +
                ", capacity=" + capacity +
                ", hospitalType='" + hospitalType + '\'' +
                ", status='" + status + '\'' +
                '}';
    }

	public Long getId() {
		// TODO Auto-generated method stub
		return null;
	}

	public void setAddress(String address) {
		// TODO Auto-generated method stub
		
	}

	public void setPhone(String phone) {
		// TODO Auto-generated method stub
		
	}
}