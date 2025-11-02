package com.rorisang.strategy_design_pattern.behaviour_classes;
import com.rorisang.strategy_design_pattern.behaviour_interfaces.QuackBehaviour;

public class Quack implements QuackBehaviour {
    @Override
    public void quack(){
        System.out.println(".....Quack duck mode activated :D ....");
    }
    
}
