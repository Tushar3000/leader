package com.leaderboard.Service;

import java.sql.Date;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.config.web.server.ServerSecurityMarker;
import org.springframework.stereotype.Service;

import com.leaderboard.Game;
import com.leaderboard.Repository.GameRepository;

@Service
public class gameServiceImpl implements gameService{

    @Autowired
    private GameRepository gameRepository;

    @Override
    public Game saveGame(Game game) {
        
        // TODO Auto-generated method stub
        return gameRepository.save(game);
        //throw new UnsupportedOperationException("Unimplemented method 'saveGame'");
    }
    public List<Game> findByNameAndDateBetween(String name,LocalDate date_s,LocalDate date_e){
    
                return gameRepository.findByNameAndDateBetween(name,date_s,date_e);
                
            }
    @Override
    public Integer NumberOfRecord() {
        // TODO Auto-generated method stub
        return gameRepository.NumberOfRecord();
    }
    @Override
    public Integer activePlayer()
    {
        return gameRepository.activePlayer();
    }

    @Override
    public Integer distSport()
    {
        return gameRepository.distSport();
    }

  
  
    
}
