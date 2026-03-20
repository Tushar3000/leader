package com.leaderboard.Controller;

import java.security.Principal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import javax.swing.JOptionPane;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.leaderboard.Game;
import com.leaderboard.User;
import com.leaderboard.DTO.UserDto;

import com.leaderboard.Service.UserService;
import com.leaderboard.Service.gameService;
import com.leaderboard.Service.leaderboardService;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;



@Controller
public class UserController {
    
    @Autowired
    private UserDetailsService userDetailsService;
    @Autowired
    RedisTemplate<String,String> redisTemplate;
    
    private UserService userService;
    
   private leaderboardService leaderboardService;

   @Autowired
   private gameService gameService;
   

    public UserController(UserService userService,leaderboardService leaderboardService)
    {
        this.userService=userService;
        this.leaderboardService=leaderboardService;
       
    }

    @GetMapping("/home")
    public String home(Model model,Principal principal)
    {
        System.out.println(principal.getName());
        UserDetails userDetails=userDetailsService.loadUserByUsername(principal.getName());
        model.addAttribute("userdetail", userDetails);
        model.addAttribute("game", new Game());
        return "home";
    }
   

    @GetMapping("/login")
    public String login(Model model,UserDto userDto)
    {
        model.addAttribute("user", userDto);
        return "login";
    }
    @GetMapping("/register")
    public String register(Model model,UserDto userDto)
    {
        model.addAttribute("user", userDto);
        return "register";
    }
    @PostMapping("/register")
    public String registerSava(@ModelAttribute("user")UserDto userDto,Model model)
    {
        User user=userService.findByUserName(userDto.getUsername());
        if(user !=null)
            {
                model.addAttribute("Userexist", user);
                return "register";
            }
            userService.save(userDto);
            return "redirect:/register?success";


    }
    @GetMapping("/game")
   
    public String addPlayer(Model model) {
        //TODO: process POST request
       
        return "home";
    }
    @PostMapping("/game")

    public String addPlayer(@ModelAttribute("game") Game ga,Principal principal,Model model ) {
        //TODO: process POST request
       
        System.out.println("get game mapping");
        gameService.saveGame(ga);
        leaderboardService.saveGame(ga.getSport(),ga.getName(),ga.getScore(),ga.getDate());
        
        UserDetails userDetails=userDetailsService.loadUserByUsername(principal.getName());
        model.addAttribute("userdetail", userDetails);
        model.addAttribute("result","values_inserted");
        System.out.println(principal.getName());
       // JOptionPane.showMessageDialog(null, "record");
        return "home";
       
        
    }
    @PostMapping("/home_load")
   @ResponseBody
    public ArrayList<Integer> home_count(Model model) {
        //TODO: process POST request
        int a=  gameService.NumberOfRecord();
        int b=gameService.distSport();
        int c=  gameService.activePlayer();
     ArrayList<Integer>arr=new ArrayList<>();
     arr.add(a);
     arr.add(b);
     arr.add(c);
    return arr;
        
    }
    @PostMapping("/activeplayer")

     public int active_player(Model model) {
         //TODO: process POST request
         System.out.println("aactive");
         int a=  gameService.activePlayer();
        System.out.println(a);
       return a;
         
     }
    

    @GetMapping("/globalLeaderBoard")
    
    public String globalLeaderBoard(Model model) {
        //TODO: process POST request
        System.out.println("Hi Global leader");
        ArrayList<ArrayList<String>>arr=leaderboardService.globaLeaderDashboard();
        model.addAttribute("List", arr);
        return "GlobalLeaderBoard";
        
    }
    @GetMapping("/scoreName")
    
    public String scoreName()
    {
       
        return "scoreName";
       // System.out.println(h);

    }
    @PostMapping("/scoreName")
    
    public String scoreName(@RequestBody String name,Model model)
    {
    
       String name1=name.substring(5);
       System.out.println(name1);
       name1=name1.toLowerCase();
        ArrayList<ArrayList<String>>h=leaderboardService.scoreName(name1);
       
        model.addAttribute("list2", h);
        return "scoreName";
       // System.out.println(h);

    }
    @GetMapping("/report")
    public String report(Model model)
    {
       
       return "date";

    }
    @PostMapping("/report")
    public String report(@RequestParam("date_e") LocalDate date_e,@RequestParam("date_s") LocalDate date_s,@RequestParam("name") String name,Model model)
    {  
       
        System.out.println("hello");
        List<Game>l=gameService.findByNameAndDateBetween(name,date_s,date_e);
        model.addAttribute("record", l);
        for(Game g:l)
            {
                System.out.println(g);
            }
        return "date";


    }
    
    
  
    


}
