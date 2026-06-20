package com.inventory.config;

import com.inventory.model.Role;
import com.inventory.model.Supplier;
import com.inventory.model.User;
import com.inventory.repository.SupplierRepository;
import com.inventory.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
public class DataSeeder {

    @Bean
    public CommandLineRunner seedData(UserRepository userRepository, SupplierRepository supplierRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (!userRepository.existsByUsername("admin")) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("Admin@123"));
                admin.setEmail("admin@inventory.com");
                admin.setRoles(Set.of(Role.ROLE_ADMIN));
                userRepository.save(admin);
            }
            if (!userRepository.existsByUsername("staff")) {
                User staff = new User();
                staff.setUsername("staff");
                staff.setPassword(passwordEncoder.encode("Staff@123"));
                staff.setEmail("staff@inventory.com");
                staff.setRoles(Set.of(Role.ROLE_STAFF));
                userRepository.save(staff);
            }
            if (supplierRepository.count() == 0) {
                Supplier supplier = new Supplier();
                supplier.setSupplierId("SUP-1001");
                supplier.setName("Global Supplies Co.");
                supplier.setEmail("contact@globalsupplies.com");
                supplier.setPhone("+1-800-555-0100");
                supplier.setAddress("123 Warehouse Blvd, Cityville");
                supplierRepository.save(supplier);
            }
        };
    }
}
