package com.leaderboard.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


import com.leaderboard.User;
import com.leaderboard.DTO.UserDto;

public interface UserRepository extends JpaRepository<User,Long>{
    User findByUsername(String username);
    User save(UserDto userDto);
   
}
