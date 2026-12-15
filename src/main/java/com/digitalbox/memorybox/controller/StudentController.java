package com.digitalbox.memorybox.controller;

import com.digitalbox.memorybox.datastructures.BST;
import com.digitalbox.memorybox.datastructures.Backtracking;
import com.digitalbox.memorybox.datastructures.BinaryTree;
import com.digitalbox.memorybox.datastructures.DynamicProgramming;
import com.digitalbox.memorybox.datastructures.ExpressionChecker;
import com.digitalbox.memorybox.datastructures.MemoryGraph;
import com.digitalbox.memorybox.datastructures.MemoryLinkedList;
import com.digitalbox.memorybox.datastructures.SearchAlgorithms;
import com.digitalbox.memorybox.datastructures.SearchHistoryStack;
import com.digitalbox.memorybox.datastructures.SortingAlgorithms;
import com.digitalbox.memorybox.model.Memory;
import com.digitalbox.memorybox.model.User;
import com.digitalbox.memorybox.repository.AnnouncementRepository;
import com.digitalbox.memorybox.repository.MemoryRepository;
import com.digitalbox.memorybox.repository.UserRepository;
import com.digitalbox.memorybox.service.EncryptionService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Controller
@RequestMapping("/student")
public class StudentController {

    
    private final MemoryRepository memoryRepository;
    private final EncryptionService encryptionService;
    private final AnnouncementRepository announcementRepository;

    @Value("${file.upload-dir}")
    private String uploadDir;

    public StudentController(UserRepository userRepository,
                             MemoryRepository memoryRepository,
                             EncryptionService encryptionService,
                             AnnouncementRepository announcementRepository) {
       
        this.memoryRepository = memoryRepository;
        this.encryptionService = encryptionService;
        this.announcementRepository = announcementRepository;
    }

    // ==================== DASHBOARD ====================
    @GetMapping("/dashboard")
    public String studentDashboard(HttpSession session, Model model) {
        User student = (User) session.getAttribute("user");
        if (student == null) {
            return "redirect:/login";
        }
        if (!"STUDENT".equalsIgnoreCase(student.getRole())) {
            return "redirect:/teacher/dashboard";
        }
        
        List<Memory> memories = memoryRepository.findByUser(student);
        
        MemoryLinkedList timeline = new MemoryLinkedList();
        for (Memory m : memories) {
            timeline.addFirst(m);
        }
        model.addAttribute("timeline", timeline.toList());
        
        SearchHistoryStack searchHistory = 
            (SearchHistoryStack) session.getAttribute("searchHistory");
        if (searchHistory == null) {
            searchHistory = new SearchHistoryStack();
        }
        model.addAttribute("searchHistory", searchHistory.getHistory());
        
        model.addAttribute("student", student);
        model.addAttribute("memories", memories);
        model.addAttribute("announcements", announcementRepository.findAllByOrderByCreatedAtDesc());
        return "student-dashboard";
    }

    // ==================== BST-BASED SEARCH ====================
    @GetMapping("/search")
    public String searchMemories(@RequestParam(required = false) String query,
                                  @RequestParam(required = false) String type,
                                  HttpSession session,
                                  Model model) {
        User student = (User) session.getAttribute("user");
        if (student == null) {
            return "redirect:/login";
        }
        
        List<Memory> allMemories = memoryRepository.findByUser(student);
        List<Memory> results;
        
        BST bst = new BST();
        for (Memory m : allMemories) {
            bst.insert(m);
        }
        
        if (query != null && !query.trim().isEmpty()) {
            results = bst.search(query);
            
            SearchHistoryStack history = 
                (SearchHistoryStack) session.getAttribute("searchHistory");
            if (history == null) {
                history = new SearchHistoryStack();
            }
            history.push(query);
            session.setAttribute("searchHistory", history);
        } else {
            results = allMemories;
        }
        
        if (type != null && !type.isEmpty()) {
            results.removeIf(m -> !m.getType().equalsIgnoreCase(type));
        }
        
        SearchHistoryStack history = 
            (SearchHistoryStack) session.getAttribute("searchHistory");
        if (history == null) {
            history = new SearchHistoryStack();
        }
        
        model.addAttribute("bstSize", bst.size());
        model.addAttribute("bstHeight", bst.height());
        model.addAttribute("searchHistory", history.getHistory());
        
        model.addAttribute("student", student);
        model.addAttribute("memories", results);
        model.addAttribute("announcements", announcementRepository.findAllByOrderByCreatedAtDesc());
        model.addAttribute("searchQuery", query);
        model.addAttribute("searchType", type);
        
        return "student-dashboard";
    }

    // ==================== ADD MEMORY ====================
    @PostMapping("/add-memory")
    public String addMemory(@RequestParam String title,
                            @RequestParam(required = false) String content,
                            @RequestParam String type,
                            @RequestParam(value = "file", required = false) MultipartFile file,
                            HttpSession session) {
        User student = (User) session.getAttribute("user");
        if (student == null) {
            return "redirect:/login";
        }
        
        Memory memory = new Memory();
        memory.setTitle(title);
        memory.setType(type);
        memory.setUser(student);
        
        if ("PHOTO".equals(type) && file != null && !file.isEmpty()) {
            try {
                File uploadFolder = new File(uploadDir);
                if (!uploadFolder.exists()) {
                    uploadFolder.mkdirs();
                }
                
                String originalFilename = file.getOriginalFilename();
                String extension = originalFilename != null && originalFilename.contains(".")
                    ? originalFilename.substring(originalFilename.lastIndexOf("."))
                    : ".jpg";
                String uniqueFilename = UUID.randomUUID().toString() + extension;
                
                Path filePath = Paths.get(uploadDir, uniqueFilename);
                Files.write(filePath, file.getBytes());
                
                memory.setFilePath(uniqueFilename);
                memory.setContent(encryptionService.encrypt("Photo: " + originalFilename));
                
            } catch (IOException e) {
                throw new RuntimeException("Failed to upload file: " + e.getMessage());
            }
        } else {
            if (content == null || content.trim().isEmpty()) {
                throw new RuntimeException("Content is required for " + type);
            }
            
            if (!ExpressionChecker.isBalanced(content)) {
                throw new RuntimeException("Content has unbalanced brackets! Please check: (), [], {}");
            }
            
            if ("PASSWORD".equals(type)) {
                int strength = ExpressionChecker.checkPasswordStrength(content);
                memory.setTitle(title + " (Strength: " + strength + "/100)");
            }
            
            memory.setContent(encryptionService.encrypt(content));
        }
        
        memoryRepository.save(memory);
        return "redirect:/student/dashboard";
    }

    // ==================== VIEW MEMORY ====================
    @GetMapping("/view-memory/{id}")
    public String viewMemory(@PathVariable Long id,
                             HttpSession session,
                             Model model) {
        User student = (User) session.getAttribute("user");
        if (student == null) {
            return "redirect:/login";
        }
        
        Memory memory = memoryRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Memory not found"));
        
        if (!memory.getUser().getId().equals(student.getId())) {
            return "redirect:/student/dashboard";
        }
        
        if (!"PHOTO".equals(memory.getType())) {
            String decryptedContent = encryptionService.decrypt(memory.getContent());
            model.addAttribute("decryptedContent", decryptedContent);
        }
        
        model.addAttribute("memory", memory);
        return "view-memory";
    }

    // ==================== DELETE MEMORY ====================
    @PostMapping("/delete-memory/{id}")
    public String deleteMemory(@PathVariable Long id, HttpSession session) {
        User student = (User) session.getAttribute("user");
        if (student == null) {
            return "redirect:/login";
        }
        
        Memory memory = memoryRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Memory not found"));
        
        if (!memory.getUser().getId().equals(student.getId())) {
            return "redirect:/student/dashboard";
        }
        
        if ("PHOTO".equals(memory.getType()) && memory.getFilePath() != null) {
            try {
                Path filePath = Paths.get(uploadDir, memory.getFilePath());
                Files.deleteIfExists(filePath);
            } catch (IOException e) {
                System.err.println("Failed to delete file: " + e.getMessage());
            }
        }
        
        memoryRepository.delete(memory);
        return "redirect:/student/dashboard";
    }

    // ==================== PASSWORD STRENGTH CHECK ====================
    @GetMapping("/check-password")
    public String checkPassword(@RequestParam String password,
                                HttpSession session,
                                Model model) {
        User student = (User) session.getAttribute("user");
        if (student == null) {
            return "redirect:/login";
        }
        
        int strength = ExpressionChecker.checkPasswordStrength(password);
        boolean balanced = ExpressionChecker.isBalanced(password);
        
        Map<String, Object> passwordStrength = new HashMap<>();
        passwordStrength.put("password", password);
        passwordStrength.put("strength", strength);
        passwordStrength.put("balanced", balanced);
        
        List<Memory> memories = memoryRepository.findByUser(student);
        MemoryLinkedList timeline = new MemoryLinkedList();
        for (Memory m : memories) {
            timeline.addFirst(m);
        }
        
        SearchHistoryStack history = 
            (SearchHistoryStack) session.getAttribute("searchHistory");
        if (history == null) {
            history = new SearchHistoryStack();
        }
        
        model.addAttribute("passwordStrength", passwordStrength);
        model.addAttribute("student", student);
        model.addAttribute("memories", memories);
        model.addAttribute("timeline", timeline.toList());
        model.addAttribute("searchHistory", history.getHistory());
        model.addAttribute("announcements", announcementRepository.findAllByOrderByCreatedAtDesc());
        
        return "student-dashboard";
    }

    // ==================== CLEAR SEARCH HISTORY ====================
    @GetMapping("/clear-history")
    public String clearHistory(HttpSession session) {
        SearchHistoryStack history = 
            (SearchHistoryStack) session.getAttribute("searchHistory");
        if (history != null) {
            history.clear();
        }
        return "redirect:/student/dashboard";
    }

    // ==================== PHASE 2: TREE TRAVERSALS DEMO ====================
    @GetMapping("/tree-demo")
    public String treeDemo(HttpSession session, Model model) {
        User student = (User) session.getAttribute("user");
        if (student == null) {
            return "redirect:/login";
        }
        
        List<Memory> memories = memoryRepository.findByUser(student);
        
        BinaryTree tree = new BinaryTree();
        tree.buildFromList(memories);
        
        Map<String, Object> treeData = new HashMap<>();
        treeData.put("inorder", tree.inorder());
        treeData.put("preorder", tree.preorder());
        treeData.put("postorder", tree.postorder());
        treeData.put("levelOrder", tree.levelOrder());
        treeData.put("size", tree.size());
        treeData.put("height", tree.height());
        treeData.put("leaves", tree.countLeaves());
        
        model.addAttribute("treeData", treeData);
        model.addAttribute("student", student);
        model.addAttribute("memories", memories);
        model.addAttribute("announcements", announcementRepository.findAllByOrderByCreatedAtDesc());
        
        return "tree-demo";
    }

    // ==================== PHASE 2: GRAPH DEMO ====================
    @GetMapping("/graph-demo")
    public String graphDemo(HttpSession session, Model model) {
        User student = (User) session.getAttribute("user");
        if (student == null) {
            return "redirect:/login";
        }
        
        List<Memory> memories = memoryRepository.findByUser(student);
        
        MemoryGraph graph = new MemoryGraph();
        
        for (Memory m : memories) {
            graph.addMemory(m.getId(), m.getTitle());
        }
        
        for (int i = 0; i < memories.size(); i++) {
            for (int j = i + 1; j < memories.size(); j++) {
                if (memories.get(i).getType().equals(memories.get(j).getType())) {
                    graph.addConnection(memories.get(i).getId(), memories.get(j).getId());
                }
            }
        }
        
        List<Long> bfsOrder = new ArrayList<>();
        List<Long> dfsOrder = new ArrayList<>();
        if (!memories.isEmpty()) {
            Long startId = memories.get(0).getId();
            bfsOrder = graph.bfs(startId);
            dfsOrder = graph.dfs(startId);
        }
        
        Map<String, Object> graphData = new HashMap<>();
        graphData.put("vertexCount", graph.getVertexCount());
        graphData.put("edgeCount", graph.getEdgeCount());
        graphData.put("bfsOrder", bfsOrder);
        graphData.put("dfsOrder", dfsOrder);
        graphData.put("graph", graph);
        
        model.addAttribute("graphData", graphData);
        model.addAttribute("student", student);
        model.addAttribute("memories", memories);
        model.addAttribute("announcements", announcementRepository.findAllByOrderByCreatedAtDesc());
        
        return "graph-demo";
    }

    // ==================== PHASE 3: SORTING DEMO ====================
    @GetMapping("/sort-demo")
    public String sortDemo(@RequestParam(required = false) String algorithm,
                           @RequestParam(required = false) String sortBy,
                           HttpSession session,
                           Model model) {
        User student = (User) session.getAttribute("user");
        if (student == null) {
            return "redirect:/login";
        }
        
        List<Memory> memories = memoryRepository.findByUser(student);
        
        if (algorithm == null) algorithm = "quick";
        if (sortBy == null) sortBy = "title";
        
        List<Memory> sortedMemories;
        long startTime;
        long endTime;
        long duration;
        
        startTime = System.nanoTime();
        
        if ("insertion".equals(algorithm)) {
            if ("date".equals(sortBy)) {
                sortedMemories = SortingAlgorithms.insertionSortByDate(memories);
            } else {
                sortedMemories = SortingAlgorithms.insertionSortByTitle(memories);
            }
        } else if ("merge".equals(algorithm)) {
            if ("type".equals(sortBy)) {
                sortedMemories = SortingAlgorithms.mergeSortByType(memories);
            } else {
                sortedMemories = SortingAlgorithms.mergeSortByTitle(memories);
            }
        } else {
            if ("date".equals(sortBy)) {
                sortedMemories = SortingAlgorithms.quickSortByDate(memories);
            } else {
                sortedMemories = SortingAlgorithms.quickSortByTitle(memories);
            }
        }
        
        endTime = System.nanoTime();
        duration = endTime - startTime;
        
        Map<String, Object> sortData = new HashMap<>();
        sortData.put("original", memories);
        sortData.put("sorted", sortedMemories);
        sortData.put("algorithm", algorithm);
        sortData.put("sortBy", sortBy);
        sortData.put("durationNanos", duration);
        sortData.put("durationMillis", duration / 1_000_000.0);
        sortData.put("itemCount", memories.size());
        
        model.addAttribute("sortData", sortData);
        model.addAttribute("student", student);
        model.addAttribute("memories", memories);
        model.addAttribute("announcements", announcementRepository.findAllByOrderByCreatedAtDesc());
        
        return "sort-demo";
    }

    // ==================== PHASE 3: SEARCH COMPARISON DEMO ====================
    @GetMapping("/search-compare")
    public String searchCompare(@RequestParam(required = false) String query,
                                HttpSession session,
                                Model model) {
        User student = (User) session.getAttribute("user");
        if (student == null) {
            return "redirect:/login";
        }
        
        List<Memory> memories = memoryRepository.findByUser(student);
        
        Map<String, Object> searchData = new HashMap<>();
        searchData.put("query", query);
        searchData.put("totalMemories", memories.size());
        
        if (query != null && !query.isEmpty()) {
            List<Memory> sortedMemories = SortingAlgorithms.mergeSortByTitle(memories);
            
            long startLinear = System.nanoTime();
            SearchAlgorithms.SearchResult linearResult = 
                SearchAlgorithms.linearSearchWithCount(memories, query);
            long endLinear = System.nanoTime();
            long linearTime = endLinear - startLinear;
            
            long startBinary = System.nanoTime();
            SearchAlgorithms.SearchResult binaryResult = 
                SearchAlgorithms.binarySearchWithCount(sortedMemories, query);
            long endBinary = System.nanoTime();
            long binaryTime = endBinary - startBinary;
            
            searchData.put("linearResults", linearResult.getMatches());
            searchData.put("linearComparisons", linearResult.getComparisons());
            searchData.put("linearTimeNanos", linearTime);
            searchData.put("linearTimeMicros", linearTime / 1_000.0);
            
            searchData.put("binaryResults", binaryResult.getMatches());
            searchData.put("binaryComparisons", binaryResult.getComparisons());
            searchData.put("binaryTimeNanos", binaryTime);
            searchData.put("binaryTimeMicros", binaryTime / 1_000.0);
            
            int linearComp = linearResult.getComparisons();
            int binaryComp = binaryResult.getComparisons();
            double improvement = linearComp > 0 ? 
                ((double)(linearComp - binaryComp) / linearComp) * 100 : 0;
            searchData.put("improvement", improvement);
        }
        
        model.addAttribute("searchData", searchData);
        model.addAttribute("student", student);
        model.addAttribute("memories", memories);
        model.addAttribute("announcements", announcementRepository.findAllByOrderByCreatedAtDesc());
        
        return "search-compare";
    }

    // ==================== PHASE 4: DP SIMILARITY ====================
    @GetMapping("/find-similar/{id}")
    public String findSimilar(@PathVariable Long id, HttpSession session, Model model) {
        User student = (User) session.getAttribute("user");
        if (student == null) return "redirect:/login";
        
        Memory targetMemory = memoryRepository.findById(id).orElse(null);
        if (targetMemory == null) return "redirect:/student/dashboard";
        
        List<Memory> allMemories = memoryRepository.findByUser(student);
        List<Map<String, Object>> similarMemories = new ArrayList<>();
        
        for (Memory m : allMemories) {
            if (!m.getId().equals(id)) {
                int similarity = DynamicProgramming.similarityPercentage(targetMemory.getTitle(), m.getTitle());
                if (similarity > 20) { // Only show meaningful matches
                    Map<String, Object> item = new HashMap<>();
                    item.put("memory", m);
                    item.put("similarity", similarity);
                    item.put("commonText", DynamicProgramming.longestCommonSubstring(targetMemory.getTitle(), m.getTitle()));
                    similarMemories.add(item);
                }
            }
        }
        
        // Sort by similarity (highest first)
        similarMemories.sort((a, b) -> (int) b.get("similarity") - (int) a.get("similarity"));
        
        model.addAttribute("targetMemory", targetMemory);
        model.addAttribute("similarMemories", similarMemories);
        model.addAttribute("student", student);
        
        return "find-similar";
    }

    // ==================== PHASE 4: BACKTRACKING PATTERN ====================
    @GetMapping("/password-pattern")
    public String passwordPattern(@RequestParam(required = false) String pattern, 
                                  HttpSession session, 
                                  Model model) {
        User student = (User) session.getAttribute("user");
        if (student == null) return "redirect:/login";
        
        if (pattern != null && !pattern.isEmpty()) {
            List<String> results = Backtracking.findPasswordPatterns(pattern, pattern.length());
            model.addAttribute("patternResults", results);
            model.addAttribute("pattern", pattern);
        }
        
        model.addAttribute("student", student);
        return "password-pattern";
    }

    // ==================== EXPORT VAULT TO TXT ====================
    @GetMapping("/export-vault")
    public ResponseEntity<byte[]> exportVault(HttpSession session) {
        User student = (User) session.getAttribute("user");
        if (student == null) {
            return ResponseEntity.status(302).header(HttpHeaders.LOCATION, "/login").build();
        }
        
        List<Memory> memories = memoryRepository.findByUser(student);
        StringBuilder content = new StringBuilder();
        
        content.append("=========================================\n");
        content.append("   DIGITAL MEMORY BOX - SECURE BACKUP\n");
        content.append("   User: ").append(student.getFullName()).append("\n");
        content.append("   Date: ").append(java.time.LocalDateTime.now()).append("\n");
        content.append("=========================================\n\n");
        
        for (Memory m : memories) {
            content.append("Title: ").append(m.getTitle()).append("\n");
            content.append("Type: ").append(m.getType()).append("\n");
            
            if (!"PHOTO".equals(m.getType())) {
                try {
                    String decrypted = encryptionService.decrypt(m.getContent());
                    content.append("Content: ").append(decrypted).append("\n");
                } catch (Exception e) {
                    content.append("Content: [Decryption Error]\n");
                }
            } else {
                content.append("Content: [Photo File: ").append(m.getFilePath()).append("]\n");
            }
            content.append("--------------------------------------------------\n");
        }
        
        byte[] fileBytes = content.toString().getBytes(StandardCharsets.UTF_8);
        
        return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"Vault_Backup_" + student.getFullName().replace(" ", "_") + ".txt\"")
            .contentType(MediaType.TEXT_PLAIN)
            .body(fileBytes);
    }
}