package com.example.usermanagement.dto;

import com.example.usermanagement.entity.Task;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskResponse {
    
    private Long id;
    private String title;
    private String description;
    private String status;
    private Long assignedUserId;
    private String assignedUserName;
    private String assignedUserEmail;
    private Long createdById;
    private String createdByName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    public static TaskResponse fromTask(Task task) {
        TaskResponse response = new TaskResponse();
        response.setId(task.getId());
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());
        response.setStatus(task.getStatus().name());
        
        if (task.getAssignedUser() != null) {
            response.setAssignedUserId(task.getAssignedUser().getId());
            response.setAssignedUserName(task.getAssignedUser().getName());
            response.setAssignedUserEmail(task.getAssignedUser().getEmail());
        }
        
        if (task.getCreatedBy() != null) {
            response.setCreatedById(task.getCreatedBy().getId());
            response.setCreatedByName(task.getCreatedBy().getName());
        }
        
        response.setCreatedAt(task.getCreatedAt());
        response.setUpdatedAt(task.getUpdatedAt());
        
        return response;
    }
}