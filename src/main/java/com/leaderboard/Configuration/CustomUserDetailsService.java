package com.leaderboard.Configuration;

import java.util.Arrays;
import java.util.Collection;

import org.springframework.beans.factory.BeanRegistrarDslMarker;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.leaderboard.User;
import com.leaderboard.Repository.UserRepository;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class CustomUserDetailsService implements UserDetailsService{
    private UserRepository userRepository;
   

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{

        User user=userRepository.findByUsername(username);
        if(user==null)
            {
                throw new UsernameNotFoundException("username or password not found");
            }
            return new CustomUserDetails(user.getUsername(),user.getPassword(),authorities(),user.getFullname());
            
    }
            
    private Collection<? extends GrantedAuthority> authorities() {
                // TODO Auto-generated method stub
                return Arrays.asList(new SimpleGrantedAuthority("USER"));
    }

    
}
