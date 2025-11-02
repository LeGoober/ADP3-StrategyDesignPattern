package com.rorisang_duck_simulator.strategy_design_pattern;
import com.rorisang_duck_simulator.strategy_design_pattern.abstract_classes.Duck;
import com.rorisang_duck_simulator.strategy_design_pattern.concrete_subclasses.MallardDuck;
public class App 
{
    public static void main( String[] args )
    {
        Duck mallardDuck = new MallardDuck();
        mallardDuck.display();
        mallardDuck.performFly();
        mallardDuck.performQuack();
    }
}
