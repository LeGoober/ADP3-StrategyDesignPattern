package com.rorisang_duck_simulator.strategy_design_pattern.abstract_classes;
import com.rorisang_duck_simulator.strategy_design_pattern.behaviour_interfaces.FlyBehaviour;
import com.rorisang_duck_simulator.strategy_design_pattern.behaviour_interfaces.QuackBehaviour;

public abstract class Duck {
    private FlyBehaviour flyBehaviour;
    private QuackBehaviour quackBehaviour;

    public Duck(){}

    public void performFly() {
        flyBehaviour.fly();
    }

    public void performQuack() {
        quackBehaviour.quack();
    }

    public abstract void display();

    public void swim(){
		System.out.println("====== 2..2..2..Ducks are swimming 2..2..2.. ======");
	}

    public void setFlyBehaviour(FlyBehaviour flyBehaviour) {
        this.flyBehaviour = flyBehaviour;
    }
    
    public void setQuackBehaviour(QuackBehaviour quackBehaviour) {
        this.quackBehaviour = quackBehaviour;
    }
}
