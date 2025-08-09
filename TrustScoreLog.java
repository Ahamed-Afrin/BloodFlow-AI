package net.blood.jsp.jdbc.model;

import javax.persistence.*;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "trust_score_logs")
public class TrustScoreLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    @Column(name = "entity_id", nullable = false)
    private Long entityId;
    
    @Column(name = "entity_type", nullable = false)
    private String entityType; // HOSPITAL or NGO
    
    @Column(name = "old_score", nullable = false)
    private Double oldScore;
    
    @Column(name = "new_score", nullable = false)
    private Double newScore;
    
    @Column(name = "change_reason", columnDefinition = "TEXT")
    private String changeReason;
    
    @Column(name = "changed_by")
    private String changedBy;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
    
    // Constructors
    public TrustScoreLog() {}
    
    public TrustScoreLog(Long entityId, String entityType, Double oldScore, Double newScore, String changeReason, String changedBy) {
        this.entityId = entityId;
        this.entityType = entityType;
        this.oldScore = oldScore;
        this.newScore = newScore;
        this.changeReason = changeReason;
        this.changedBy = changedBy;
    }
    
    // Getters and Setters
    public int getId() { return id; }
    public void setId1(int ngo) { this.id = ngo; }
    
    public Long getEntityId() { return entityId; }
    public void setEntityId(Long entityId) { this.entityId = entityId; }
    
    public String getEntityType() { return entityType; }
    public void setEntityType(String entityType) { this.entityType = entityType; }
    
    public Double getOldScore() { return oldScore; }
    public void setOldScore(Double oldScore) { this.oldScore = oldScore; }
    
    public Double getNewScore() { return newScore; }
    public void setNewScore(Double newScore) { this.newScore = newScore; }
    
    public String getChangeReason() { return changeReason; }
    public void setChangeReason(String changeReason) { this.changeReason = changeReason; }
    
    public String getChangedBy() { return changedBy; }
    public void setChangedBy(String changedBy) { this.changedBy = changedBy; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

	

	public void setId(int int1) {
		// TODO Auto-generated method stub
		
	}

	

	public void setActionType(String parameter) {
		// TODO Auto-generated method stub
		
	}

	public void setScoreDelta(float float1) {
		// TODO Auto-generated method stub
		
	}

	public void setReason(String reason) {
		// TODO Auto-generated method stub
		
	}

	public void setEvaluationDate(LocalDateTime now) {
		// TODO Auto-generated method stub
		
	}

	public String getFactors() {
		// TODO Auto-generated method stub
		return null;
	}

	public Timestamp getLastUpdated() {
		// TODO Auto-generated method stub
		return null;
	}

	public void setLastUpdated(Timestamp timestamp) {
		// TODO Auto-generated method stub
		
	}

	public void setFactors(String string) {
		// TODO Auto-generated method stub
		
	}


}