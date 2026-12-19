package com.design.creational_patterns;


/**
 * Abstract Factory. Provides an interface for creating a whole family of related objects 
 * without naming their concrete classes, so objects from the same family are always used 
 * together.
 * 
 * UML Diagram - Spiral Notebook, Page - 36
 * */

// Abstract products
interface Button{
	void render();
}

interface Checkbox{
	void render();
}


// Concrete products: light family
class LightButton implements Button{
	@Override
	public void render() {
		System.out.println("Rendering LIGHT button");
	}
}

class LightCheckbox implements Checkbox{
	@Override
	public void render() {
		System.out.println("Rendering LIGHT Checkbox");
	}
}


// Concrete products: dark family
class DarkButton implements Button{
	@Override
	public void render() {
		System.out.println("Rendering DARK button");
	}
}


class DarkCheckbox implements Checkbox{
	@Override
	public void render() {
		System.out.println("Rendering DARK checkbox");
	}
}

// Abstract Factory: one creation method per product in family
interface UiFactory{
	Button createButton();
	Checkbox createCheckbox();
}

// Concrete factories: each one produces a matching family
class LightThemeFactory implements UiFactory{
	@Override
	public Button createButton() {
		return new LightButton();
	}
	
	@Override
	public Checkbox createCheckbox() {
		return new LightCheckbox();
	}
}


class DarkThemeFctory implements UiFactory{
	@Override
	public Button createButton() {
		return new DarkButton();
	}
	
	@Override
	public Checkbox createCheckbox() {
		return new DarkCheckbox();
	}
}


class GUIApplication{
	private final Button button;
	private final Checkbox checkbox;
	
	GUIApplication(UiFactory factory){
		this.button = factory.createButton();
		this.checkbox = factory.createCheckbox();
	}
	
	void render() {
		button.render();
		checkbox.render();
	}
}

public class B_AbstractFactoryDemo {

	public static void main(String[] args) {
		System.out.println("Light Theme");
		new GUIApplication(new LightThemeFactory()).render();
	}

}
