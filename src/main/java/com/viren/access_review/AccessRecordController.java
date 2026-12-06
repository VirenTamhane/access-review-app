package com.viren.access_review;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping("/api/access-records")
public class AccessRecordController {
    
    private final AccessRecordRepository repository;

    public AccessRecordController(AccessRecordRepository repository) {
        this.repository = repository;
    }

    @GetMapping 
    public List<AccessRecord> getAllRecords() {
        return repository.findAll();
    }

    @PostMapping("/{id}/certify")
    public AccessRecord certify(@PathVariable Long id) {
        AccessRecord record = repository.findById(id).orElseThrow();
        record.setStatus("CERTIFIED");
        return repository.save(record);
    }

    @PostMapping("/{id}/revoke")
    public AccessRecord revoke(@PathVariable Long id) {
        AccessRecord record = repository.findById(id).orElseThrow();
        record.setStatus("REVOKED");
        return repository.save(record);
    }

}