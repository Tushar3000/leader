package com.leaderboard.DTO;

import jakarta.annotation.Generated;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor

@Getter
@Setter
public class UserDto {
    private String username;
    private String password;
    private String fullname;
    public String toString()
    {
        return "UserDto[username="+username+" , password="+password+"]";
    }
}
