package net.blood.jsp.jdbc.model;

import java.sql.Date;

public class RedistributionLog {
    private int id;
    private int sourceBankId;
    private int targetBankId;
    private String bloodType;
    private int quantity;
    private Date transferDate;
    private RedistributionStatus status;

    public enum RedistributionStatus {
        PENDING, IN_PROGRESS, COMPLETED, CANCELLED, FAILED
    }

    // Constructors
    public RedistributionLog() {}

    public RedistributionLog(int sourceBankId, int targetBankId, String bloodType, 
                           int quantity, Date transferDate, RedistributionStatus status) {
        this.sourceBankId = sourceBankId;
        this.targetBankId = targetBankId;
        this.bloodType = bloodType;
        this.quantity = quantity;
        this.transferDate = transferDate;
        this.status = status;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getSourceBankId() { return sourceBankId; }
    public void setSourceBankId(int sourceBankId) { this.sourceBankId = sourceBankId; }

    public int getTargetBankId() { return targetBankId; }
    public void setTargetBankId(int targetBankId) { this.targetBankId = targetBankId; }

    public String getBloodType() { return bloodType; }
    public void setBloodType(String bloodType) { this.bloodType = bloodType; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public Date getTransferDate() { return transferDate; }
    public void setTransferDate(Date transferDate) { this.transferDate = transferDate; }

    public RedistributionStatus getStatus() { return status; }
    public void setStatus(RedistributionStatus status) { this.status = status; }

    @Override
    public String toString() {
        return "RedistributionLog{" +
                "id=" + id +
                ", sourceBankId=" + sourceBankId +
                ", targetBankId=" + targetBankId +
                ", bloodType='" + bloodType + '\'' +
                ", quantity=" + quantity +
                ", transferDate=" + transferDate +
                ", status=" + status +
                '}';
    }
}