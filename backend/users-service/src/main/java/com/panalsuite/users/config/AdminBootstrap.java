package com.panalsuite.users.config;
import com.panalsuite.users.entity.Role;
import com.panalsuite.users.entity.*;
import com.panalsuite.users.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;
@Configuration public class AdminBootstrap {
 @Bean CommandLineRunner seed(AccountRepository repo,PasswordEncoder encoder){return args->{if(!repo.existsByRole(Role.ADMINISTRADOR)){String secret=System.getenv("PANAL_ADMIN_PASSWORD");if(secret==null||secret.length()<8||secret.getBytes(java.nio.charset.StandardCharsets.UTF_8).length>72)throw new IllegalStateException("Configura PANAL_ADMIN_PASSWORD (8 a 72 bytes)");Account a=new Account();a.username="admin";a.passwordHash=encoder.encode(secret);a.role=Role.ADMINISTRADOR;repo.save(a);}};}
}