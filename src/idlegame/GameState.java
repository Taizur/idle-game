package idlegame;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class GameState {
	private double lines;
	private double linesPerSecond;
	private int numJuniorDevs;
	private double devPrice;
	private double createProgramPrice;
	private int numPrograms;
	private double globalMultiplier = 1.0;
	private int programPoints = 0;
	private final double PROGRAM_PRICE_MULTIPLIER = 1.25;
	private final String SAVE_FILE = "save.txt";
	private int betterIDELevel = 0;
	private double betterIDEPrice = 1;
	private double devsMultiplier = 1;
	private double betterIDETruePrice = 1;
	private boolean ergonomicKeyboard = false;
	private int lifetimeProgramPoints = 0;
	private int launchStartupPrice = 15;
	private int startupCapital;
	private double startupPriceMultiplier = 1.25;
	
	
	public GameState() {
		lines = 1.0;
		linesPerSecond = 1.0;
		numJuniorDevs = 0;
		devPrice = 10;
		createProgramPrice = 1000;
		launchStartupPrice = 15;
	}
	
	//getters
	public double getLines() {
		return lines;
	}
	
	public double getLinesPerSecond() {
		return linesPerSecond;
	}
	
	
	public int getNumJuniorDevs() {
		return numJuniorDevs;
	}
	
	public double getDevPrice() {
		return devPrice;
	}
	
	public double getCreateProgramPrice() {
		return createProgramPrice;
	}
	
	public double getBetterIDEPrice() {
		return betterIDEPrice;
	}
	
	public int getBetterIDELevel() {
		return betterIDELevel;
	}
	
	public int getProgramPoints() {
		return programPoints;
	}
	
	 public double getDevsMultiplier() {
		 return devsMultiplier;
	 }
	 
	 public boolean getErgonomicKeyboard() {
		 return ergonomicKeyboard;
	 }
	 
	 public int getLifetimeProgramPoints() {
		 return lifetimeProgramPoints;
	 }
	 
	 public int getLaunchStartupPrice() {
		 return launchStartupPrice;
	 }
	
	 public int getStartupCapital() {
		 return startupCapital;
	 }
	 
	 
	 
	//helper methods
	public void hireDev() {
		if (lines >= devPrice) {
			lines -= devPrice;
			numJuniorDevs ++;
			devPrice = (int) (devPrice * 1.12);
			
			updateLinesPerSecond();
		}
	}
	
	
	public void updateLinesPerSecond() {
		linesPerSecond = (numJuniorDevs * devsMultiplier) +1; 
	}
	
	public void tick() {
		lines += (linesPerSecond * 0.1);
	}
	
	public void createProgram() {
		int tempProgramPoints = calculateProgramPoints();

		programPoints += tempProgramPoints;
		numPrograms += tempProgramPoints;
		lifetimeProgramPoints += tempProgramPoints;
		
		for (int i = 0; i < tempProgramPoints; i++) {
			createProgramPrice *= PROGRAM_PRICE_MULTIPLIER;
		}
		lines = 0;
		numJuniorDevs = 0;
		devPrice = 10.0;
		linesPerSecond = 1.0 + (numJuniorDevs * devsMultiplier);
		
		
	}
	
	public int calculateProgramPoints() {
		double tempLines = lines;
		double tempPrice = createProgramPrice;
		int points = 0;
		
		while (tempLines >= tempPrice) {
			tempLines -= tempPrice;
			points ++;
			tempPrice *= PROGRAM_PRICE_MULTIPLIER;
		}
		
		return points;
	}
	
	public boolean canCreateProgram() {
		return (lines > createProgramPrice);
	}
	
	public void saveGame() {
		try {
			PrintWriter writer = new PrintWriter(SAVE_FILE);
			
			writer.println(lines);
			writer.println(linesPerSecond);
			writer.println(numJuniorDevs);
			writer.println(devPrice);
			writer.println(globalMultiplier);
			writer.println(programPoints);
			writer.println(createProgramPrice);
			writer.println(numPrograms);
			writer.println(betterIDEPrice);
			writer.println(betterIDELevel);
			writer.println(devsMultiplier);
			writer.println(betterIDETruePrice);
			writer.println(ergonomicKeyboard);
			writer.println(lifetimeProgramPoints);
			writer.println(launchStartupPrice);
			writer.println(startupCapital);
			
			
			writer.close();
		}
		catch (FileNotFoundException e) {
			System.out.println("Could not save game.");
		}
	}
	
	public void loadGame() {
		try {
			File saveFile = new File(SAVE_FILE);
			Scanner reader = new Scanner(saveFile);
			
			lines = reader.nextDouble();
			linesPerSecond = reader.nextDouble();
			numJuniorDevs = reader.nextInt();
			devPrice = reader.nextDouble();
			globalMultiplier = reader.nextDouble();
			programPoints = reader.nextInt();
			createProgramPrice = reader.nextDouble();
			numPrograms = reader.nextInt();
			betterIDEPrice = reader.nextDouble();
			betterIDELevel = reader.nextInt();
			devsMultiplier = reader.nextDouble();
			betterIDETruePrice = reader.nextDouble();
			ergonomicKeyboard = reader.nextBoolean();
			lifetimeProgramPoints = reader.nextInt();
			launchStartupPrice = reader.nextInt();
			startupCapital = reader.nextInt();
			
			reader.close();
		}
		
		catch (FileNotFoundException e) {
			System.out.println("No save file found. Starting new game.");
			
		}
		
	}
	
	public void buyBetterIDE() {
	    int price = (int) betterIDEPrice;

	    if (programPoints >= price) {
	        programPoints -= price;

	        devsMultiplier *= 1.5;
	        betterIDELevel++;

	        betterIDETruePrice *= 1.5;
	        betterIDEPrice = (int) betterIDETruePrice;

	        updateLinesPerSecond();
	    }
	}
	
	public boolean canBuyBetterIDE() {
		if (programPoints >= betterIDEPrice) {
			return true;
		} else {
			return false;
		}
	}
	
	public void newSave() {
		lines = 1;
		linesPerSecond = 1.0;
		numJuniorDevs = 0;
		devPrice = 10.0;
		
		programPoints = 0;
		numPrograms = 0;
		createProgramPrice = 1000.0;
		
		devsMultiplier = 1.0;
		betterIDELevel = 0;
		betterIDEPrice = 1.0;
		
		saveGame();
	}

	public void buyErgonomicKeyboard() {
		if (programPoints >= 4) {
			programPoints -= 4;
			ergonomicKeyboard = true;
			devsMultiplier *=4;
		}
	}
	
	public void launchStartup() {
		int gainedCapital = calculateStartupCapital();
		
		if (gainedCapital <= 0) {
			return;
		}
		
		startupCapital += gainedCapital;
		
		for (int i = 0; i< gainedCapital; i++) {
			launchStartupPrice = (int) (launchStartupPrice * startupPriceMultiplier + 1);
		}
		
		lines = 0;
		linesPerSecond = 1;
		numJuniorDevs = 0;
		devPrice = 10;
		createProgramPrice = 1000;
		numPrograms = 0;
		programPoints = 0;
		lifetimeProgramPoints = 0;
		betterIDELevel = 0;
		betterIDEPrice = 1;
		devsMultiplier = 1;
		betterIDETruePrice = 1;
		ergonomicKeyboard = false;
		
		updateLinesPerSecond();
	}
	
	public int calculateStartupCapital() {
		int tempProgramPoints = lifetimeProgramPoints;
		int tempLaunchStartupPrice = launchStartupPrice;
		int tempCapital = 0;
		
		while (tempProgramPoints >= tempLaunchStartupPrice) {
			tempProgramPoints -= tempLaunchStartupPrice;
			tempCapital++;
			
			tempLaunchStartupPrice = (int) (tempLaunchStartupPrice * startupPriceMultiplier + 1);
		}
		return tempCapital;
	}
}

