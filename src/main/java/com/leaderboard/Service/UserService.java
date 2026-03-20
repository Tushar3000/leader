package com.leaderboard.Service;

import java.util.List;


import com.leaderboard.User;
import com.leaderboard.DTO.UserDto;

public interface UserService {
    User findByUserName(String username);
    User save(UserDto userDto);
   
    
}
