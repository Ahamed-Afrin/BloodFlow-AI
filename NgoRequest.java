package net.blood.jsp.jdbc.model;

import java.time.LocalDateTime;

public class NgoRequest {
    private int id;
    private int ngoId;
    private String bloodType;
    private int quantityRequested;
    private String urgencyLevel;
    private LocalDateTime requestedAt;
    private RequestStatus status;

    public enum RequestStatus {
        PENDING, APPROVED, REJECTED, FULFILLED, CANCELLED
    }

    // Constructors
    public NgoRequest() {}

    public NgoRequest(int ngoId, String bloodType, int quantityRequested, 
                     String urgencyLevel, LocalDateTime requestedAt, RequestStatus status) {
        this.ngoId = ngoId;
        this.bloodType = bloodType;
        this.quantityRequested = quantityRequested;
        this.urgencyLevel = urgencyLevel;
        this.requestedAt = requestedAt;
        this.status = status;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getNgoId() { return ngoId; }
    public void setNgoId(int ngoId) { this.ngoId = ngoId; }

    public String getBloodType() { return bloodType; }
    public void setBloodType(String bloodType) { this.bloodType = bloodType; }

    public int getQuantityRequested() { return quantityRequested; }
    public void setQuantityRequested(int quantityRequested) { this.quantityRequested = quantityRequested; }

    public String getUrgencyLevel() { return urgencyLevel; }
    public void setUrgencyLevel(String urgencyLevel) { this.urgencyLevel = urgencyLevel; }

    public LocalDateTime getRequestedAt() { return requestedAt; }
    public void setRequestedAt(LocalDateTime requestedAt) { this.requestedAt = requestedAt; }

    public RequestStatus getStatus() { return status; }
    public void setStatus(RequestStatus status) { this.status = status; }

    // Convenience methods for backward compatibility
    public java.sql.Date getRequestDate() {
        if (requestedAt != null) {
            return java.sql.Date.valueOf(requestedAt.toLocalDate());
        }
        return null;
    }

    public void setRequestDate(java.sql.Date requestDate) {
        if (requestDate != null) {
            this.requestedAt = requestDate.toLocalDate().atStartOfDay();
        }
    }

    @Override
    public String toString() {
        return "NgoRequest{" +
                "id=" + id +
                ", ngoId=" + ngoId +
                ", bloodType='" + bloodType + '\'' +
                ", quantityRequested=" + quantityRequested +
                ", urgencyLevel='" + urgencyLevel + '\'' +
                ", requestedAt=" + requestedAt +
                ", status=" + status +
                '}';
    }
}