package com.example.usermanagement.config;

import com.example.usermanagement.entity.Role;
import com.example.usermanagement.entity.Task;
import com.example.usermanagement.entity.User;
import com.example.usermanagement.repository.RoleRepository;
import com.example.usermanagement.repository.TaskRepository;
import com.example.usermanagement.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    
    private static final Logger logger = LoggerFactory.getLogger(DataInitializer.class);
    
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final TaskRepository taskRepository;
    private final PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        logger.info("Initializing database with sample data...");
        
        // Create Roles
        Role adminRole = createRoleIfNotExists("ADMIN");
        Role managerRole = createRoleIfNotExists("MANAGER");
        Role userRole = createRoleIfNotExists("USER");
        
        // Create Users
        User admin = createUserIfNotExists(
            "Admin User",
            "admin@example.com",
            "Admin@123",
            Set.of(adminRole)
        );
        
        User manager = createUserIfNotExists(
            "Manager User",
            "manager@example.com",
            "Manager@123",
            Set.of(managerRole)
        );
        
        User user1 = createUserIfNotExists(
            "John Doe",
            "john@example.com",
            "User@123",
            Set.of(userRole)
        );
        
        User user2 = createUserIfNotExists(
            "Jane Smith",
            "jane@example.com",
            "User@123",
            Set.of(userRole)
        );
        
        User multiRoleUser = createUserIfNotExists(
            "Multi Role User",
            "multi@example.com",
            "Multi@123",
            Set.of(managerRole, userRole)
        );
        
        // Create Sample Tasks
        createTaskIfNotExists(
            "Complete Project Documentation",
            "Write comprehensive documentation for the user management system",
            user1,
            manager,
            Task.TaskStatus.IN_PROGRESS
        );
        
        createTaskIfNotExists(
            "Code Review",
            "Review pull requests for authentication module",
            user2,
            manager,
            Task.TaskStatus.PENDING
        );
        
        createTaskIfNotExists(
            "Database Optimization",
            "Optimize database queries for better performance",
            user1,
            admin,
            Task.TaskStatus.PENDING
        );
        
        createTaskIfNotExists(
            "Security Audit",
            "Perform security audit on JWT implementation",
            multiRoleUser,
            admin,
            Task.TaskStatus.COMPLETED
        );
        
        logger.info("Database initialization completed successfully!");
        logger.info("Sample credentials:");
        logger.info("Admin - Email: admin@example.com, Password: Admin@123");
        logger.info("Manager - Email: manager@example.com, Password: Manager@123");
        logger.info("User - Email: john@example.com, Password: User@123");
    }
    
    private Role createRoleIfNotExists(String roleName) {
        return roleRepository.findByName(roleName)
                .orElseGet(() -> {
                    Role role = new Role(roleName);
                    Role savedRole = roleRepository.save(role);
                    logger.info("Created role: {}", roleName);
                    return savedRole;
                });
    }
    
    private User createUserIfNotExists(String name, String email, String password, Set<Role> roles) {
        return userRepository.findByEmail(email)
                .orElseGet(() -> {
                    User user = new User();
                    user.setName(name);
                    user.setEmail(email);
                    user.setPassword(passwordEncoder.encode(password));
                    user.setRoles(roles);
                    User savedUser = userRepository.save(user);
                    logger.info("Created user: {} with email: {}", name, email);
                    return savedUser;
                });
    }
    
    private Task createTaskIfNotExists(String title, String description, User assignedUser, 
                                       User createdBy, Task.TaskStatus status) {
        Task task = new Task();
        task.setTitle(title);
        task.setDescription(description);
        task.setAssignedUser(assignedUser);
        task.setCreatedBy(createdBy);
        task.setStatus(status);
        task.setCreatedAt(LocalDateTime.now());
        Task savedTask = taskRepository.save(task);
        logger.info("Created task: {} assigned to: {}", title, assignedUser.getName());
        return savedTask;
    }
}