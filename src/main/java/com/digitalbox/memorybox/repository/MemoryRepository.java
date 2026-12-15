package com.digitalbox.memorybox.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.digitalbox.memorybox.model.Memory;
import com.digitalbox.memorybox.model.User;

public interface MemoryRepository extends JpaRepository<Memory, Long> {
    List<Memory> findByUser(User user);
    
    List<Memory> findByUserAndTitleContainingIgnoreCase(User user, String title);
    
    List<Memory> findByUserAndType(User user, String type);
}