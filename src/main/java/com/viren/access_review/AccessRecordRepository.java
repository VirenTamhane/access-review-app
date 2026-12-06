package com.viren.access_review;

import org.springframework.data.jpa.repository.JpaRepository;

public interface  AccessRecordRepository extends JpaRepository<AccessRecord, Long> {
    
}
