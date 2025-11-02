package com.rorisang_duck_simulator.strategy_design_pattern.behaviour_classes;

import com.rorisang_duck_simulator.strategy_design_pattern.behaviour_interfaces.QuackBehaviour;

public class Squeak implements QuackBehaviour {
    @Override
    public void quack(){
        System.out.println(".....Squeak duck mode activated :D ....");
    }
    
}
