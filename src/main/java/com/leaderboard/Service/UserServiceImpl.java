package com.leaderboard.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import com.leaderboard.User;
import com.leaderboard.DTO.UserDto;

import com.leaderboard.Repository.UserRepository;

@Service
public class UserServiceImpl  implements UserService{
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    private UserRepository userRepository;
  
    private final RedisTemplate<String,String> redisTemplate;
    public UserServiceImpl(UserRepository userRepository,RedisTemplate<String,String> redisTemplate)
    {
        this.userRepository=userRepository;
        this.redisTemplate=redisTemplate;
    }
    @Override
    public User findByUserName(String username)
    {
        return userRepository.findByUsername(username);
    }
    @Override
    public User save(UserDto userDto)
    {
        User user=new User(userDto.getUsername(),passwordEncoder.encode(userDto.getPassword()),userDto.getFullname());
       return userRepository.save(user);
    }
    
    
   
  
   
    
}
