package com.design.creational_patterns;

/**
 *  Guarantees that a class has exactly one instance and gives the whole program a single, 
 *  well-known way to get it.
 * */

class AppConfig{
	private String theme = "light";
	
	// Private constructor: nobody outside this class can call new AppConfig()
	private AppConfig() {
		System.out.println("AppConfig instance created(this line prints only once)");
	}
	
	
	// Holder class: the JVM loads it only when getInstance() is first called,
	//and class loading is thread safe, so no explicit locking is needed
	private static class Holder{
		public static final AppConfig INSTANCE = new AppConfig();
	}
	
	// Global access point
	public static AppConfig getInstance() {
		return Holder.INSTANCE;
	}
	
	public String getTheme() {
		return this.theme;
	}
	
	public void setTheme(String theme) {
		this.theme = theme;
	}
}

public class C_SingletonDemo {

	public static void main(String[] args) {
		AppConfig first = AppConfig.getInstance();
		AppConfig second = AppConfig.getInstance();
		
		first.setTheme("dark");
		
		System.out.println(second.getTheme());
		System.out.println(first == second);
		
	}
}
