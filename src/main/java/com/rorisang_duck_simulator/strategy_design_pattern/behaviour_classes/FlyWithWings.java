package com.rorisang_duck_simulator.strategy_design_pattern.behaviour_classes;

import com.rorisang_duck_simulator.strategy_design_pattern.behaviour_interfaces.FlyBehaviour;

public class FlyWithWings implements FlyBehaviour {
    @Override
    public void fly(){
		System.out.println(".....Flying duck mode activated :P ....");
	}
}
