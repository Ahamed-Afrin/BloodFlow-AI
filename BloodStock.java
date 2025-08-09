package net.blood.jsp.jdbc.model;

import javax.persistence.*;

import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "blood_stock")
public class BloodStock {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "hospital_id", nullable = false)
    private int hospitalId;
    
    @Column(name = "blood_type", nullable = false)
    private String bloodType;
    
    @Column(name = "quantity", nullable = false)
    private Integer quantity;
    
    @Column(name = "expiry_date")
    private LocalDate expiryDate;
    
    @Column(name = "last_updated")
    private LocalDateTime lastUpdated;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private StockStatus status = StockStatus.AVAILABLE;
    
    public enum StockStatus {
        AVAILABLE, RESERVED, EXPIRED, USED
    }
    
    @PrePersist
    @PreUpdate
    protected void onUpdate() {
        lastUpdated = LocalDateTime.now();
    }
    
    // Constructors
    public BloodStock() {}
    
    public BloodStock(int hospitalId, String bloodType, Integer quantity, LocalDate expiryDate) {
        this.hospitalId = hospitalId;
        this.bloodType = bloodType;
        this.quantity = quantity;
        this.expiryDate = expiryDate;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public int getHospitalId() { return hospitalId; }
    public void setHospitalId(int i) { this.hospitalId = i; }
    
    public String getBloodType() { return bloodType; }
    public void setBloodType(String bloodType) { this.bloodType = bloodType; }
    
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    
    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate date) { this.expiryDate = date; }
    
    public LocalDateTime getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(LocalDateTime lastUpdated) { this.lastUpdated = lastUpdated; }
    
    public StockStatus getStatus() { return status; }
    public void setStatus(StockStatus status) { this.status = status; }

	public void setUnits(int int1) {
		// TODO Auto-generated method stub
		
	}

	public void setReceivedDate(Date valueOf) {
		// TODO Auto-generated method stub
		
	}

	public void setHospitalId1(int int1) {
		// TODO Auto-generated method stub
		
	}

	public void setExpiryDate(Date valueOf) {
		// TODO Auto-generated method stub
		
	}
}