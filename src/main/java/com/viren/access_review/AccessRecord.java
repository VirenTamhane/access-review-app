package com.viren.access_review;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity 
public class AccessRecord {
    
    @Id 
    @GeneratedValue 
    private long id;

    private String userName;
    private String systemName;
    private String accessLevel;
    private String status;

    public AccessRecord () {

    }

    public AccessRecord (String userName, String systemName, String accessLevel, String status) {
        this.userName = userName;
        this.systemName = systemName;
        this.accessLevel = accessLevel;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public String getSystemName() { return systemName; }
    public void setSystemName(String systemName) { this.systemName = systemName; }
    public String getAccessLevel() { return accessLevel; }
    public void setAccessLevel(String accessLevel) { this.accessLevel = accessLevel; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

}
