package idlegame;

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
		linesPerSecond = numAgents +1; 
	}
	
	public void tick() {
		lines += (linesPerSecond * 0.1);
	}
	
	public void createProgram() {
		createProgramPrice *= PROGRAM_PRICE_MULTIPLIER;
		int tempProgramPoints = calculateProgramPoints();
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
	
	
	
	
	
}
