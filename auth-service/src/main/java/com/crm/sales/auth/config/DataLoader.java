package com.crm.sales.auth.config;

import com.crm.sales.auth.entity.Role;
import com.crm.sales.auth.entity.User;
import com.crm.sales.auth.repository.RoleRepository;
import com.crm.sales.auth.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class DataLoader implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataLoader.class);

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Create roles if they don't exist
        Role adminRole = findOrCreateRole(1L, "SALES_ADMIN");
        Role repRole = findOrCreateRole(2L, "SALES_REP");
        Role managerRole = findOrCreateRole(3L, "SALES_MANAGER");

        // Create users if they don't exist
        createUserIfNotExists("sales_admin", "password", "admin@oraclecrm.com", 1L, adminRole);
        createUserIfNotExists("sales_representative", "password", "rep@oraclecrm.com", 2001L, repRole);
        createUserIfNotExists("sales_manager", "password", "manager@oraclecrm.com", 3001L, managerRole);

        log.info("=== DataLoader complete. Test users: sales_admin / sales_representative / sales_manager (password: 'password') ===");
    }

    private Role findOrCreateRole(Long id, String name) {
        return roleRepository.findByName(name).orElseGet(() -> {
            Role role = new Role();
            role.setId(id);
            role.setName(name);
            log.info("Creating role: {}", name);
            return roleRepository.save(role);
        });
    }

    private void createUserIfNotExists(String username, String rawPassword, String email, Long resourceId, Role role) {
        if (userRepository.findByUsername(username).isEmpty()) {
            User user = new User();
            user.setUsername(username);
            user.setPassword(passwordEncoder.encode(rawPassword));
            user.setEmail(email);
            user.setResourceId(resourceId);
            user.setEnabled('Y');
            user.setRoles(Set.of(role));
            userRepository.save(user);
            log.info("Created user: {} with role: {}", username, role.getName());
        } else {
            log.info("User '{}' already exists, skipping.", username);
        }
    }
}
