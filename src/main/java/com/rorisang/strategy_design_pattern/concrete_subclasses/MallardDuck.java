package com.rorisang.strategy_design_pattern.concrete_subclasses;
import com.rorisang.strategy_design_pattern.abstract_classes.Duck;
import com.rorisang.strategy_design_pattern.behaviour_interfaces.FlyBehaviour;
import com.rorisang.strategy_design_pattern.behaviour_interfaces.QuackBehaviour;

public class MallardDuck extends Duck {
    public MallardDuck() {
        FlyBehaviour flyBehaviour = () -> System.out.println("====== I'm flying with wings! ======");
        QuackBehaviour quackBehaviour = () -> System.out.println("====== Quack Quack! ======");
        setFlyBehaviour(flyBehaviour);
        setQuackBehaviour(quackBehaviour);
    }    

    @Override
    public void display() {
        System.out.println("====== I'm a Mallard Duck ======");
    }
    
}
