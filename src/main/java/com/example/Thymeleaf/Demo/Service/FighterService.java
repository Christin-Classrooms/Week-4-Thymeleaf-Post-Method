package com.example.Thymeleaf.Demo.Service;

import com.example.Thymeleaf.Demo.Model.Fighter;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FighterService {

    private List<Fighter> fighters;   
    private static int nextId = 6;
    public FighterService() {
        fighters = new ArrayList<>();
        fighters.add(new Fighter(1, "Fighter1", 1000, 50.0, 5.0));
        fighters.add(new Fighter(2, "Fighter2", 1200, 60.0, 7.0));
        fighters.add(new Fighter(3, "Fighter3", 1100, 55.0, 6.0));
        fighters.add(new Fighter(4, "Fighter4", 1300, 65.0, 8.0));
        fighters.add(new Fighter(5, "Fighter5", 1400, 70.0, 9.0));
        
    }

    public List<Fighter> getAllFighters() {
        
        return fighters;
    }


     public void addFighter(Fighter fighter) {
        fighter.setId(nextId++);
        fighters.add(fighter);
    }




}
