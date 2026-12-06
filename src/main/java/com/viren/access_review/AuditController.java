package com.viren.access_review;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping("/api/audit")
@CrossOrigin(origins = "http://localhost:5173")
public class AuditController {
    private final AuditEntryRepository auditRepository;

    public AuditController(AuditEntryRepository auditRepository) {
        this.auditRepository = auditRepository;
    }

    @GetMapping 
    public List<AuditEntry> getAuditLog() {
        return auditRepository.findAll();
    }
}
