package idlegame;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		
		double mass = 0.0;
		double massPerSecond = 1.0;
		boolean running = true;
		
		while (running) {
			System.out.println("\nMass " + mass);
			System.out.println("Mass per second " + massPerSecond);
			System.out.println("1. Wait 1 second.");
			System.out.println("2. Quit");
			System.out.print("Choose: ");
			
			String choice = scnr.nextLine();
			
			if (choice.equals("1")) {
				mass += massPerSecond;
				
			}
			else if (choice.equals("2")) {
				running = false;
			
			} else {
				System.out.println("Invalid choice");
			}
		}
		System.out.println("goodbye!");
	}

}
