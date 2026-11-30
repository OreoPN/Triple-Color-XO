package project;

import java.util.*;

public class Player {
    public Player(String name, String symbol){
        if(!name.isEmpty()){
            this.name = name;
        }
        if(!symbol.isEmpty()){
            this.symbol = symbol;
        }
        amount = new HashMap<String, Integer>();
        amount.put("red", 2);
        amount.put("yellow", 3);
        amount.put("green", 3);
    }

    public Map<String, Integer> amount;
    public String name = "Player";
    public String symbol = "";
}
