package com.viren.access_review;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity 
public class AuditEntry {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long recordId;
    private String action;
    private String performedBy;
    private LocalDateTime timestamp;
    
    public AuditEntry() {

    }

    public AuditEntry(Long recordId, String action, String performedBy, LocalDateTime timestamp) {
        this.recordId = recordId;
        this.action = action;
        this.performedBy = performedBy;
        this.timestamp = timestamp;
    }

    public long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public long getRecordId() { return recordId; }
    public void setRecordId(Long recordId) { this.recordId = recordId; }

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public String getPerformedBy() { return performedBy; }
    public void setPerformedBy(String performedBy) { this.performedBy = performedBy; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}
