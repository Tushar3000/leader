package com.leaderboard.Repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Repository;

import com.leaderboard.Game;

import io.lettuce.core.dynamic.annotation.Param;

import java.time.Instant;
import java.time.LocalDate;


@Repository
public interface GameRepository extends JpaRepository<Game,Integer> {
   
    
    List<Game> findByNameAndDateBetween(@Param("name") String name,@Param("date_s") LocalDate date_s, @Param("date_e") LocalDate date_e);
    @Query(value="Select COUNT(*) from game",nativeQuery=true)
    Integer NumberOfRecord();
    @Query(value="select count(distinct(name)) from game",nativeQuery=true)
    Integer activePlayer();
    @Query(value="select count(distinct(sport)) from game",nativeQuery = true)
    Integer distSport();
} 


    

