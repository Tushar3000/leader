package com.leaderboard.Configuration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;


//"/home","/game","/globalLeaderBoard","/scoreName","/report"
@Configuration
@EnableWebSecurity
public class SecurityConfig{
    
    @Autowired
    CustomUserDetailsService customUserDetailsService;

    @Bean
    public static PasswordEncoder passwordEncoder()
    {
        return new BCryptPasswordEncoder();
    }
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
    {
        http.csrf((csrf)->csrf.disable()).authorizeHttpRequests(
            auth->auth.requestMatchers("/register","/login","/home_load","/activeplayer").permitAll()
            .anyRequest().authenticated()
            
        )
        .formLogin(form->form
            .loginPage("/login")
            .loginProcessingUrl("/login")
            .defaultSuccessUrl("/home",true).permitAll()
        )
        .logout(logout->logout
            .invalidateHttpSession(true)
            .clearAuthentication(true)
            .logoutUrl("/logout")
            .logoutSuccessUrl("/login?logout")
            .permitAll()
        );
        return http.build();
        
    }

    public void configureGlobal(AuthenticationManagerBuilder auth) throws Exception{
        auth.userDetailsService(customUserDetailsService).passwordEncoder(passwordEncoder());
    }

}
