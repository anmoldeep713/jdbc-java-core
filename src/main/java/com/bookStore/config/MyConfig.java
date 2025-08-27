
package com.bookStore.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class MyConfig {

    // In-memory user details configuration
    @Bean
    UserDetailsService createUser() {
        return new InMemoryUserDetailsManager(
            User.withUsername("guest")
                .password(passwordEncoder().encode("dummy")) // Use encoded password
                .roles("USER")
                .build(),
            User.withUsername("master")
                .password(passwordEncoder().encode("pass")) // Use encoded password
                .roles("ADMIN")
                .build()
        );
    }

    // Security filter chain to configure HTTP security
 @Bean
SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http
        .authorizeRequests(auth -> auth
            .antMatchers("/book_register").hasRole("ADMIN")  // Admin-only
            .antMatchers("/","/available_books", "/my_books", "/editBook/**", "/deleteBook/**", "/mylist/**").hasAnyRole("USER", "ADMIN")
            .anyRequest().authenticated()
        )
        .formLogin(login -> login
            .defaultSuccessUrl("/", true) // 🔄 Always redirect to "/" after login
            .permitAll()
        )

        .logout(logout -> logout
            .logoutSuccessUrl("/logout-page")
            .permitAll()
        )
        .exceptionHandling(ex -> ex
            .accessDeniedPage("/error-page")
        );

    return http.build();
}

    // Password encoder for BCrypt
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();  // Use BCrypt password encoding
    }
}
