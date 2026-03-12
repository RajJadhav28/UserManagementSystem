package com.example.usermanagement.controller;

import com.example.usermanagement.dto.TaskResponse;
import com.example.usermanagement.dto.UserResponse;
import com.example.usermanagement.security.CustomUserDetails;
import com.example.usermanagement.service.TaskService;
import com.example.usermanagement.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'USER')")
public class UserController {
    
    private final UserService userService;
    private final TaskService taskService;
    
    @GetMapping("/profile")
    public ResponseEntity<UserResponse> getMyProfile() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        
        UserResponse user = userService.getUserByEmail(userDetails.getEmail());
        return ResponseEntity.ok(user);
    }
    
    @GetMapping("/tasks")
    public ResponseEntity<List<TaskResponse>> getMyTasks() {
        List<TaskResponse> tasks = taskService.getMyTasks();
        return ResponseEntity.ok(tasks);
    }
}