package com.viren.access_review;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping("/api/access-records")
@CrossOrigin(origins = "http://localhost:5173")
public class AccessRecordController {
    
    private final AccessRecordRepository repository;
    private final AuditEntryRepository auditrepository;

    public AccessRecordController(AccessRecordRepository repository, AuditEntryRepository auditRepository) {
        this.repository = repository;
        this.auditrepository = auditRepository;
    }

    @GetMapping 
    public List<AccessRecord> getAllRecords() {
        return repository.findAll();
    }

    @PostMapping("/{id}/certify")
    public AccessRecord certify(@PathVariable Long id) {
        AccessRecord record = repository.findById(id).orElseThrow();
        record.setStatus("CERTIFIED");
        AccessRecord saved = repository.save(record);
        auditrepository.save(new AuditEntry(id, "CERTIFIED", "reviewer", LocalDateTime.now()));
        return saved;
    }

    @PostMapping("/{id}/revoke")
    public AccessRecord revoke(@PathVariable Long id) {
        AccessRecord record = repository.findById(id).orElseThrow();
        record.setStatus("REVOKED");
        AccessRecord saved = repository.save(record);
        auditrepository.save(new AuditEntry(id, "REVOKED", "reviewer", LocalDateTime.now()));
        return saved;
    }

}