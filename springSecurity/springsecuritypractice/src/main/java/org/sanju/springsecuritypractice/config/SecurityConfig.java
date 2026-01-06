package org.sanju.springsecuritypractice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/signup", "/login", "/hello").permitAll()
                        .requestMatchers("/mentor/**").hasRole("MENTOR")
                        .requestMatchers("/student/**").hasRole("STUDENT")
                        .requestMatchers("/superadmin/**").hasRole("SUPERADMIN")
                        .anyRequest().authenticated()
                )
//                .formLogin(form -> form
//                        .loginPage("/login")
//                        .successHandler((request, response, authentication) -> {
//                            response.setStatus(200);
//                            response.getWriter().write("Login Successful");
//                        })
//                        .failureHandler((request, response, exception) -> {
//                            response.setStatus(401);
//                            response.getWriter().write("Authentication Failed. Invalid username or password.");
//                        })
//                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessHandler(
                                (request, response, authentication) -> {
                                    response.setStatus(200);
                                }
                        )
                )
                .httpBasic(withDefaults());

                return http.build();

    }

    // Provide AuthenticationManager to be used in controller or elsewhere
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }

//    public AuthenticationSuccessHandler customSuccessHandler() {
//        return (request, response, authentication) -> {
//
//            String role = authentication
//                    .getAuthorities()
//                    .iterator()
//                    .next()
//                    .getAuthority();
//
//            if(role.equals("ROLE_MENTOR")) {
//                response.sendRedirect("/mentor/home");
//            } else {
//                response.sendRedirect("/student/home");
//            }
//
//        };
//    }
}
