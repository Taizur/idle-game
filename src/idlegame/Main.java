package idlegame;

import java.util.Scanner;

public class Main {
	static String choice = "";
	static boolean running = true;
	
	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		
		GameState state = new GameState();
		
		
		while (running) {
			displayMenu(state);
			choice = takeInput(scnr);
			handleChoice(choice, state);
		}
		
			
	}
	
	public static void displayMenu(GameState state) {
		System.out.println("\nMass " + state.getMass());
		System.out.println("Mass per second " + state.getMassPerSecond());
		System.out.println("1. Wait 1 second.");
		System.out.println("2. Quit");
		System.out.println("3. Buy Generator");
		System.out.print("Choose: ");
	}
	
	public static String takeInput(Scanner scnr) {
		String choice = scnr.nextLine();
		return choice;
	}
	
	public static void waitOneSecond(String mass, String massPerSecond) {
		mass += massPerSecond;
		System.out.println("Mass per second increasted to " + massPerSecond + ".");
	}
	
	
	
	public static void handleChoice (String choice, GameState state) {
		switch (choice) {
		case "1":
			state.waitOneSecond();
			break;
		case "2":
			System.out.println("Goodbye.");
			running = false;
			break;
		case "3":
			state.buyGenerator();
			break;
		default:
			System.out.println("Invalid input");
			break;
			
			
		}

	}
}

