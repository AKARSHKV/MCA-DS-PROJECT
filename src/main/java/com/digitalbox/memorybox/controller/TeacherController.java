package com.digitalbox.memorybox.controller;
import com.digitalbox.memorybox.datastructures.GreedyAlgorithm;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.digitalbox.memorybox.model.Announcement;
import com.digitalbox.memorybox.model.User;
import com.digitalbox.memorybox.repository.AnnouncementRepository;
import com.digitalbox.memorybox.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/teacher")
public class TeacherController {

    
    private final AnnouncementRepository announcementRepository;

    public TeacherController(UserRepository userRepository,
                             AnnouncementRepository announcementRepository) {
       
        this.announcementRepository = announcementRepository;
    }

    @GetMapping("/dashboard")
    public String teacherDashboard(HttpSession session, Model model) {
        User teacher = (User) session.getAttribute("user");
        if (teacher == null) {
            return "redirect:/login";
        }
        if (!"TEACHER".equalsIgnoreCase(teacher.getRole())) {
            return "redirect:/student/dashboard";
        }
        
        List<Announcement> announcements = announcementRepository.findAllByOrderByCreatedAtDesc();
        model.addAttribute("teacher", teacher);
        model.addAttribute("announcements", announcements);
        return "teacher-dashboard";
    }

        @PostMapping("/post-announcement")
    public String postAnnouncement(@RequestParam String title,
                                   @RequestParam String message,
                                   @RequestParam(required = false) String priority,
                                   HttpSession session) {
        User teacher = (User) session.getAttribute("user");
        if (teacher == null) {
            return "redirect:/login";
        }
        
        Announcement announcement = new Announcement();
        announcement.setTitle(title);
        announcement.setMessage(message);
        
        // ========== GREEDY ALGORITHM INTEGRATION ==========
        // Auto-detect priority based on keywords if not manually set
        if (priority == null || priority.isEmpty() || "AUTO".equals(priority)) {
            announcement.setPriority(GreedyAlgorithm.determinePriority(title, message));
        } else {
            announcement.setPriority(priority);
        }
        
        announcement.setTeacher(teacher);
        
        announcementRepository.save(announcement);
        return "redirect:/teacher/dashboard";
    }

    @PostMapping("/delete-announcement/{id}")
    public String deleteAnnouncement(@PathVariable Long id, HttpSession session) {
        User teacher = (User) session.getAttribute("user");
        if (teacher == null) {
            return "redirect:/login";
        }
        
        Announcement announcement = announcementRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Announcement not found"));
        
        // Security: Make sure this announcement was posted by this teacher
        if (!announcement.getTeacher().getId().equals(teacher.getId())) {
            return "redirect:/teacher/dashboard";
        }
        
        announcementRepository.delete(announcement);
        return "redirect:/teacher/dashboard";
    }
}