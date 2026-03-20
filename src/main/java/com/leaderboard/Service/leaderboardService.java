package com.leaderboard.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.stereotype.Service;

@Service
public class leaderboardService {
    
    @Autowired
    RedisTemplate<String,String>redisTemplate;
    
    public void saveGame(String game,String name,Integer score,LocalDate date) {
        
        name=name.toLowerCase();
        game=game.toLowerCase();
        // TODO Auto-generated method stub
    redisTemplate.opsForZSet().add(game, name,score);
       redisTemplate.opsForSet().add("games",game);
       long a=redisTemplate.opsForSet().add("player:"+name+"game:",game);
     
        
        
    }
    public ArrayList<ArrayList<String>> globaLeaderDashboard()
    {
        Set<String> game=redisTemplate.opsForSet().members("games");
        System.out.println(game);
        ArrayList<ArrayList<String>>top=new ArrayList<>();
        for(String ga:game)
            {
                //chnages for maybe not needed
               Set<ZSetOperations.TypedTuple<String>>tuple=redisTemplate.opsForZSet().reverseRangeWithScores(ga, 0, 0);
               
               for ( ZSetOperations.TypedTuple<String> t: tuple) {
                ArrayList<String>b=new ArrayList<>();
                b.add(ga);
                b.add(t.getValue());
                b.add(String.valueOf(t.getScore()));
                top.add(b);
                
               }
            }
            return top;
    }
    public ArrayList<ArrayList<String>> scoreName(String name)
    {
        
        Set<String> z=redisTemplate.opsForSet().members("player:"+name+"game:");
        ArrayList<ArrayList<String>>l=new ArrayList<>();
        for(String zse:z)
            {
              int count=0;
                Set<ZSetOperations.TypedTuple<String>>tuple=redisTemplate.opsForZSet().reverseRangeWithScores(zse, 0, -1);
                for ( ZSetOperations.TypedTuple<String> t: tuple) {
                    count++;
                 
                    if(t.getValue().equals(name))
                    {
                        
                        ArrayList<String>m=new ArrayList<>();
                       // if(t.getValue().equals(name))
                       
                        m.add(String.valueOf(t.getScore()));
                        m.add(t.getValue());
                        m.add(zse);
                        m.add(String.valueOf(count));
                        l.add(m);
                   }
                }
                   
            }
       //System.out.println(l);
       
        return l;
    }
}
