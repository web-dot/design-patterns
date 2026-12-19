package com.design.creational_patterns;

/**
 * Defines a method for creating an object in a base class, but lets subclasses decide which
 * concrete class is instantiated. The code that uses the object works only with the product's 
 * interface.
 * 
 * UML Diagram - Spiral Notebook, Page - 36
 * */

interface Notification {
	void send(String message);
}

class EmailNotification implements Notification{
	@Override
	public void send(String message) {
		System.out.println("Sending EMAIL: " + message);
	}
}

class SmsNotification implements Notification{
	@Override
	public void send(String message) {
		System.out.println("Sending SMS: " + message);
	}
}

// creator : declares factory method
abstract class NotificationSender{
	// The factory method: subclasses decide which notification to create
	protected abstract Notification createNotification();
	
	// Business logic that uses the product without knowing its concrete class
	public void notifyUser(String message) {
		Notification notification = createNotification();
		notification.send(message);
	}
}


// Concrete creators
class EmailSender extends NotificationSender{
	@Override
	protected Notification createNotification() {
		return new EmailNotification();
	}
}

class SmsSender extends NotificationSender{
	@Override
	protected Notification createNotification() {
		return new SmsNotification();
	}
}

public class A_FactoryMethodDemo {
	public static void main(String[] args) {
		NotificationSender sender = new EmailSender();
		sender.notifyUser("Your order has shipped");
		
		sender = new SmsSender();
		sender.notifyUser("Your OTP is 173563");
	}
}
