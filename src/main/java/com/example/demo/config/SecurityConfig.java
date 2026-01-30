package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Security configuration class that defines authentication rules,
 * role-based access control, and user credentials.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilter(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(requests -> requests
                        .requestMatchers("/*.css", "/images/**", "/js/**").permitAll()
                        .requestMatchers("/topics/**").hasRole("PROMOTER")
                        .requestMatchers("/main/**").hasRole("OZ")
                        .requestMatchers("/student/**").hasRole("STUDENT")
                        .requestMatchers("/prodziekan/**").hasRole("PRODZIEKAN")
                        .anyRequest().authenticated())
                .formLogin(form -> form.defaultSuccessUrl("/", true).permitAll())
                .logout(logout -> logout.logoutSuccessUrl("/login").permitAll());

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails student = User.withDefaultPasswordEncoder()
                .username("neville.longbottom@pwr.edu.pl")
                .password("student")
                .roles("STUDENT")
                .build();

        UserDetails promoter = User.withDefaultPasswordEncoder()
                .username("rimus.lupin@pwr.edu.pl")
                .password("promoter")
                .roles("PROMOTER")
                .build();

        UserDetails oz = User.withDefaultPasswordEncoder()
                .username("dolores.umbridge@pwr.edu.pl")
                .password("oz")
                .roles("OZ")
                .build();

        UserDetails prodziekan = User.withDefaultPasswordEncoder()
                .username("minerva.mcgonall@pwr.edu.pl")
                .password("prodziekan")
                .roles("PRODZIEKAN")
                .build();

        return new InMemoryUserDetailsManager(student, promoter, oz, prodziekan);
    }
}