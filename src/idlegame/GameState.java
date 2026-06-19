package idlegame;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class GameState {
	private double lines;
	private double linesPerSecond;
	private int numAgents;
	private double agentPrice;
	private double createProgramPrice;
	private int numPrograms;
	private double globalMultiplier = 1.0;
	private int programPoints = 0;
	private final double PROGRAM_PRICE_MULTIPLIER = 1.5;
	private final String SAVE_FILE = "save.txt";
	private int betterPromptsLevel = 0;
	private double betterPromptsPrice = 1;
	private double agentsMultiplier = 1;
	
	public GameState() {
		lines = 0.0;
		linesPerSecond = 1.0;
		numAgents = 0;
		agentPrice = 10;
		createProgramPrice = 1000;
	}
	
	//getters
	public double getLines() {
		return lines;
	}
	
	public double getLinesPerSecond() {
		return linesPerSecond;
	}
	
	
	public int getNumAgents() {
		return numAgents;
	}
	
	public double getAgentPrice() {
		return agentPrice;
	}
	
	public double getCreateProgramPrice() {
		return createProgramPrice;
	}
	
	public double getBetterPromptsPrice() {
		return betterPromptsPrice;
	}
	
	public int getBetterPromptsLevel() {
		return betterPromptsLevel;
	}
	
	public double getProgramPoints() {
		return programPoints;
	}
	
	
	//helper methods
	public void buyAgent() {
		if (lines >= agentPrice) {
			lines -= agentPrice;
			numAgents ++;
			agentPrice *= 1.5;
			
			updateLinesPerSecond();
		}
	}
	
	
	public void updateLinesPerSecond() {
		linesPerSecond = (numAgents * agentsMultiplier) +1; 
	}
	
	public void tick() {
		lines += (linesPerSecond * 0.1);
	}
	
	public void createProgram() {
		int tempProgramPoints = calculateProgramPoints();
		createProgramPrice *= PROGRAM_PRICE_MULTIPLIER;
		programPoints += tempProgramPoints;
		numPrograms += tempProgramPoints;
		lines = 0;
		linesPerSecond = 1.0;
		numAgents = 1;
		agentPrice = 10.0;
		
		
	}
	
	public int calculateProgramPoints() {
		double tempLines = lines;
		double tempPrice = createProgramPrice;
		int points = 0;
		
		while (tempLines > tempPrice) {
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
			writer.println(numAgents);
			writer.println(agentPrice);
			writer.println(globalMultiplier);
			writer.println(programPoints);
			writer.println(createProgramPrice);
			writer.println(numPrograms);
			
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
			numAgents = reader.nextInt();
			agentPrice = reader.nextDouble();
			globalMultiplier = reader.nextDouble();
			programPoints = reader.nextInt();
			createProgramPrice = reader.nextDouble();
			numPrograms = reader.nextInt();
			
			reader.close();
		}
		
		catch (FileNotFoundException e) {
			System.out.println("No save file found. Starting new game.");
			
		}
		
	}
	
	public void buyBetterPrompts() {
		
		if (programPoints >= betterPromptsPrice) {
			agentsMultiplier += 0.25;
			betterPromptsLevel += 1;
			betterPromptsPrice *= 2;
			programPoints -= 1;
			updateLinesPerSecond();
		}
	}
	
	public boolean canBuyBetterPrompts() {
		if (programPoints >= betterPromptsPrice) {
			return true;
		} else {
			return false;
		}
	}
	
	
	
}
