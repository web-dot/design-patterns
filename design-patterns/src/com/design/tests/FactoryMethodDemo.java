package com.design.tests;

interface Notification{
	void send(String message);
}

class EmailNotification implements Notification{
	@Override
	public void send(String message) {
		System.out.println("Sending EMAIL: " + message);
	}
}

class SMSNotification implements Notification{
	@Override
	public void send(String message) {
		System.out.println("Sending SMS: " + message);
	}
}

class PushNotification implements Notification{
	@Override
	public void send(String message) {
		System.out.println("Sending PUSH notifiacation: " + message);
	}
}

abstract class NotificationSender{
	// Factory method
	public abstract Notification createNotification();
	
	public void notifyUser(String message) {
		Notification notification = createNotification();
		notification.send(message);
	}
}

class EmailSender extends NotificationSender{
	@Override
	public Notification createNotification() {
		return new EmailNotification();
	}
}

class SMSSender extends NotificationSender{
	@Override
	public Notification createNotification() {
		return new SMSNotification();
	}
}

class PushSender extends NotificationSender{
	@Override
	public Notification createNotification() {
		return new PushNotification();
	}
}

public class FactoryMethodDemo {
	public static void main(String[] args) {
		NotificationSender sender = new EmailSender();
		sender.notifyUser("email is sent to the email id");
		sender = new SMSSender();
		sender.notifyUser("OTP is 375819");
		sender = new PushSender();
		sender.notifyUser("Login to check todays offers");
	}
	
}
