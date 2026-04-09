package com.example.UserAuth.init;
import com.example.UserAuth.model.Role;
import com.example.UserAuth.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    private final RoleRepository roleRepo;

    @Override
    public void run(String... args){
        if(roleRepo.findAll().isEmpty()){
            Role userRole = new Role();
            userRole.setName(Role.RoleName.ROLE_USER);

            Role adminRole = new Role();
            adminRole.setName(Role.RoleName.ROLE_ADMIN);

            roleRepo.save(userRole);
            roleRepo.save(adminRole);

            System.out.println("✅ Roles inserted");
        }
    }
}
