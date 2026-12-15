package com.digitalbox.memorybox.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.digitalbox.memorybox.model.Announcement;

public interface AnnouncementRepository extends JpaRepository<Announcement, Long> {
    List<Announcement> findAllByOrderByCreatedAtDesc();
}
