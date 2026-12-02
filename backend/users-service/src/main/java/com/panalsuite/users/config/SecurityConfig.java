package com.panalsuite.users.config;
import com.panalsuite.users.repository.*;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.Customizer;
@Configuration public class SecurityConfig {
 @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
 @Bean UserDetailsService userDetailsService(AccountRepository repo){return name->repo.findByUsername(name).map(a->User.withUsername(a.username).password(a.passwordHash).roles(a.role.name()).build()).orElseThrow(()->new UsernameNotFoundException("Usuario no encontrado"));}
 @Bean SecurityFilterChain filter(HttpSecurity http)throws Exception{return http.csrf(c->c.disable()).sessionManagement(s->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS)).authorizeHttpRequests(a->a.requestMatchers("/api/auth/login").authenticated().requestMatchers("/api/users","/api/users/**").hasRole("ADMINISTRADOR").dispatcherTypeMatchers(jakarta.servlet.DispatcherType.ERROR).permitAll().anyRequest().denyAll()).httpBasic(Customizer.withDefaults()).build();}
}