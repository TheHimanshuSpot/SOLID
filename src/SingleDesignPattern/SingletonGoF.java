package SingleDesignPattern;

import java.util.Scanner;

public class SingletonGoF {
	
	public static void main(String... args) {
		
		
		System.out.println("start");
		Scanner scanner = new Scanner(System.in);
		scanner.next();
		
		SingletonGoF.getInstance();
		SingletonGoF.getInstance();
		SingletonGoF.getInstance();
		System.out.println("terminated");
		
		
		
	}
	
	
	
	private static SingletonGoF instance;
	
	private SingletonGoF() {
		System.out.println("instance created in private constructor");
	}
	
	public static SingletonGoF getInstance() {
		if(instance==null) {
			System.out.println("here");
			instance = new SingletonGoF();
			}
		return instance;
	}

}
