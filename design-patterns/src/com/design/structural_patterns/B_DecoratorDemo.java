package com.design.structural_patterns;

abstract class Beverage{
	abstract String getDescription();
	abstract double getCost();
}

class Espresso extends Beverage{
	@Override
	public String getDescription() {
		return "espresso";
	}
	
	@Override
	public double getCost() {
		return 4.00;
	}
}

class Decaf extends Beverage{
	@Override
	public String getDescription() {
		return "decaf";
	}
	
	@Override
	public double getCost() {
		return 6.00;
	}
}

/**
 * Instead of introducing classes with combinations with the add-ons
 * like - EspressoWithMocha, EspressoWithCaramel we will introduce a
 * add-on decorator 
 * */


abstract class AddonDecorator extends Beverage{
	public final Beverage beverage;
	AddonDecorator(Beverage B) {
		this.beverage = B;
	}
}


class CaramelDecorator extends AddonDecorator{
	public CaramelDecorator(Beverage beverage) {
		super(beverage);
	}
	
	@Override
	String getDescription() {
		return this.beverage.getDescription() + " + caramel";
	}
	
	@Override
	double getCost() {
		return this.beverage.getCost() + 2.00;
	}
}

class MochaDecorator extends AddonDecorator{
	public MochaDecorator(Beverage beverage) {
		super(beverage);
	}
	
	@Override
	String getDescription() {
		return this.beverage.getDescription() + " + mocha";
	}
	
	@Override
	double getCost() {
		return this.beverage.getCost() + 3.00;
	}
}

public class B_DecoratorDemo {
	public static void main(String[] args) {
		
		Beverage b1 = new Espresso();
		System.out.println(new MochaDecorator(new CaramelDecorator(b1)).getCost());
		System.out.println(new MochaDecorator(new CaramelDecorator(b1)).getDescription());
		System.out.println();
		System.out.println(new MochaDecorator(b1).getCost());
		System.out.println(new MochaDecorator(b1).getDescription());
	}

}
