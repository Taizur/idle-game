package idlegame;

public class GameState {
	private double lines;
	private double linesPerSecond;
	private int numAgents;
	private double agentPrice;
	private double globalMultiplier = 1.0;
	
	public GameState() {
		lines = 0.0;
		linesPerSecond = 1.0;
		numAgents = 0;
		agentPrice = 10;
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
	
	
	//mass methods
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
	
	
	
	
	
	
}
