package com.leaderboard.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Service;

import com.leaderboard.Game;


public interface gameService {
    Game saveGame(Game game);
   
    List<Game> findByNameAndDateBetween(String name,LocalDate date_s,LocalDate date_e);
    
    Integer NumberOfRecord();
    Integer activePlayer();
    Integer distSport();
}
