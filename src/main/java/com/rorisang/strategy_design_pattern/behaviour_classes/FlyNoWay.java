package com.rorisang.strategy_design_pattern.behaviour_classes;

import com.rorisang.strategy_design_pattern.behaviour_interfaces.FlyBehaviour;

public class FlyNoWay implements FlyBehaviour {
    @Override
    	public void fly(){
		System.out.println(".....Flying duck mode activated :P ....");
	}
}
