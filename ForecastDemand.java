package net.blood.jsp.jdbc.model;

import javax.persistence.*;

import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "forecast_demand")
public class ForecastDemand {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "hospital_id", nullable = false)
    private Long hospitalId;
    
    @Column(name = "blood_type", nullable = false)
    private String bloodType;
    
    @Column(name = "predicted_demand", nullable = false)
    private Integer predictedDemand;
    
    @Column(name = "forecast_date", nullable = false)
    private LocalDate forecastDate;
    
    @Column(name = "confidence_level")
    private Double confidenceLevel;
    
    @Column(name = "algorithm_used")
    private String algorithmUsed;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
    
    // Constructors
    public ForecastDemand() {}
    
    public ForecastDemand(Long hospitalId, String bloodType, Integer predictedDemand, LocalDate forecastDate, Double confidenceLevel, String algorithmUsed) {
        this.hospitalId = hospitalId;
        this.bloodType = bloodType;
        this.predictedDemand = predictedDemand;
        this.forecastDate = forecastDate;
        this.confidenceLevel = confidenceLevel;
        this.algorithmUsed = algorithmUsed;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getHospitalId() { return hospitalId; }
    public void setHospitalId(Long hospitalId) { this.hospitalId = hospitalId; }
    
    public String getBloodType() { return bloodType; }
    public void setBloodType(String bloodType) { this.bloodType = bloodType; }
    
    public Integer getPredictedDemand() { return predictedDemand; }
    public void setPredictedDemand(Integer predictedDemand) { this.predictedDemand = predictedDemand; }
    
    public LocalDate getForecastDate() { return forecastDate; }
    public void setForecastDate(LocalDate date) { this.forecastDate = date; }
    
    public Double getConfidenceLevel() { return confidenceLevel; }
    public void setConfidenceLevel(Double confidenceLevel) { this.confidenceLevel = confidenceLevel; }
    
    public String getAlgorithmUsed() { return algorithmUsed; }
    public void setAlgorithmUsed(String algorithmUsed) { this.algorithmUsed = algorithmUsed; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

	public void setRegion(String parameter) {
		// TODO Auto-generated method stub
		
	}

	public void setForecastDate(Date valueOf) {
		// TODO Auto-generated method stub
		
	}
}