package idlegame;

public class GameState {
	private static double mass;
	private static double massPerSecond;
	private static int numGens;
	private static double generatorPrice;
	private static double globalMultiplier = 1.0;
	
	public GameState() {
		mass = 0.0;
		massPerSecond = 1.0;
		numGens = 0;
		generatorPrice = 10;
	}
	
	//getters
	public double getMass() {
		return mass;
	}
	
	public double getMassPerSecond() {
		return massPerSecond;
	}
	
	
	public int numGens() {
		return numGens();
	}
	
	public double getGeneratorPrice() {
		return generatorPrice;
	}
	
	
	//mass methods
	public void buyGenerator() {
		if (mass >= generatorPrice) {
			mass -= generatorPrice;
			numGens ++;
			generatorPrice *= 1.5;
			
			updateMassPerSecond();
		} else {
			System.out.println("Not enough mass.");
		}
	}
	
	public void waitOneSecond() {
		mass += massPerSecond;
		System.out.println("Mass increasted to " + mass);
	}
	
	public void updateMassPerSecond() {
		massPerSecond = numGens +1; 
	}
	
	
	
	
	
	
}
