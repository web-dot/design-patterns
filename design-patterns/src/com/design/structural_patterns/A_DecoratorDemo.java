package com.design.structural_patterns;

/**
 * Adds extra behavior to an object by wrapping it in another object that has the same interface.
 * Wrappers can be stacked at runtime, which is a flexible alternative to creating many 
 * subclasses.
 * Note: check spiral notebook -P-36 for UML
 * */

interface Coffee{
	String getDescription();
	double getCost();
}

class SimpleCoffee implements Coffee{
	@Override
	public String getDescription() {
		return "simple coffee";
	}
	
	@Override
	public double getCost() {
		return 2.00;
	}
}

abstract class CoffeeDecorator implements Coffee{
	protected final Coffee wrapped;
	
	public CoffeeDecorator(Coffee wrapped) {
		this.wrapped = wrapped;
	}
}

class MilkDecorator extends CoffeeDecorator{
	public MilkDecorator(Coffee wrapped) {
		super(wrapped);
	}
	
	@Override
	public String getDescription() {
		return wrapped.getDescription() + " + milk";
	}
	
	@Override
	public double getCost() {
		return wrapped.getCost() + 0.70;
	}
}


class SugarDecorator extends CoffeeDecorator{
	public SugarDecorator(Coffee wrapped) {
		super(wrapped);
	}
	
	@Override
	public String getDescription() {
		return wrapped.getDescription() + " + sugar";
	}
	
	@Override
	public double getCost() {
		return wrapped.getCost() + 0.20;
	}
}

class CreamDecorator extends CoffeeDecorator{
	public CreamDecorator(Coffee wrapped) {
		super(wrapped);
	}
	
	@Override
	public String getDescription() {
		return wrapped.getDescription() + " + cream";
	}
	
	@Override
	public double getCost() {
		return wrapped.getCost() + 0.70;
	}
}

public class A_DecoratorDemo {
	public static void main(String[] args) {
		Coffee order = new SimpleCoffee();
		
		order = new MilkDecorator(order);
		order = new SugarDecorator(order);
		order = new CreamDecorator(order);
		order = new SugarDecorator(order);
		System.out.println(order.getDescription() + " : " +  String.format("%.2f", order.getCost()));
	}
}
