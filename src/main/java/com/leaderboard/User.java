package com.leaderboard;

import org.jspecify.annotations.Nullable;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="users")

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String username;
    private String password;
    private String fullname;

    public String toString()
    {
        return "User [id="+ id +" , username="+username+" , password="+password+"]";
    }

    public User(String username2, String encode, String fullname2) {
        this.username=username2;
        this.password=encode;
        this.fullname=fullname2;
    }


   


    
}
