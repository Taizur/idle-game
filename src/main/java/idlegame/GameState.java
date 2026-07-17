 package idlegame;

import idlegame.save.SaveData;
import idlegame.save.SaveManager;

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
	private int betterIDELevel = 0;
	private double betterIDEPrice = 1;
	private double devsMultiplier = 1;
	private double betterIDETruePrice = 1;
	private boolean ergonomicKeyboard = false;
	private int lifetimeProgramPoints = 0;
	private int launchStartupPrice;
	private int startupCapital;
	private double startupPriceMultiplier = 1.25;
	private boolean unlockedSeniorDevs = false;
	private int numSeniorDevs;
	private int seniorDevPrice;
	private final int SAVE_VERSION = 2;
	private int lifetimeStartupCapital;
	private boolean officeRented = false;
	private double automatedProgramProgress;
	private boolean unlockedAiServerFarm = false;
	private boolean focusAiModeEnabled = false;
	private int juniorDevAiContribution = 1;
	private int seniorDevAiContribution = 10;
	private double buildAiProgress = 0;
	private final int AI_PROGRESS_NEEDED = 10000;
	private int numAI = 0;
	private final int PROGRAM_PROGRESS_NEEDED = 60;
	private boolean ideAiIntegrationUnlocked = false;
	
	
	public GameState() {
		lines = 1.0;
		linesPerSecond = 1.0;
		numJuniorDevs = 0;
		devPrice = 10;
		createProgramPrice = 1000;
		launchStartupPrice = 10;
		numSeniorDevs = 0;
		seniorDevPrice = 500;
		lifetimeStartupCapital = 0;
		automatedProgramProgress = 0;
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
	 
	 public double getGlobalMultiplier() {
		 return globalMultiplier;
	 }
	 
	 public int getNumPrograms() {
		 return numPrograms;
	 }
	 
	 public double getBetterIDETruePrice() {
		 return betterIDETruePrice;
	 }
	 
	 public boolean getUnlockedSeniorDevs() {
		 return unlockedSeniorDevs;
	 }
	 
	 public int getNumSeniorDevs() {
		 return numSeniorDevs;
	 }
	 
	 public int getSeniorDevPrice() {
		 return seniorDevPrice;
	 }
	 
	 public boolean getOfficeRented() {
		 return officeRented;
	 }

	 public boolean getFocusAiModeEnabled() { return focusAiModeEnabled; }

	 public boolean getAiServerFarmUnlocked() { return unlockedAiServerFarm; }

	public double getBuildAiProgress() { return buildAiProgress; }

	public double getAutomatedProgramProgress() { return automatedProgramProgress; }

	public int getAiProgressNeeded() { return AI_PROGRESS_NEEDED; }

	public int getProgramProgressNeeded() { return PROGRAM_PROGRESS_NEEDED; }

	public int getNumAI() { return numAI; }

	public boolean getIdeAiIntegrationUnlocked() { return ideAiIntegrationUnlocked; }
	 
	 
	 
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
		linesPerSecond = ((numJuniorDevs * devsMultiplier) + (numSeniorDevs * 100) +1) * globalMultiplier; 
	}
	
	public void tick() {
		if (!focusAiModeEnabled) {
			lines += (linesPerSecond * 0.1);
		} else {
			buildAiProgress += calculateAiProgressPerSecond() * 0.1;
			while (buildAiProgress >= AI_PROGRESS_NEEDED){
				buildAiProgress -= AI_PROGRESS_NEEDED;
				numAI +=1;
			}
		}
		automatedProgramProgress += calculateProgramProgressPerSecond() * 0.1;
		while (automatedProgramProgress >= PROGRAM_PROGRESS_NEEDED) {
			automatedProgramProgress -= PROGRAM_PROGRESS_NEEDED;
			programPoints += 1;
			lifetimeProgramPoints += 1;
		}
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
		updateLinesPerSecond();
		
		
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
		return (lines >= createProgramPrice);
	}
	
	public void saveGame() {
		SaveData data = toSaveData();
		SaveManager.save(data);
	}
	
	public SaveData toSaveData() {
		SaveData data = new SaveData();
		
	    data.lines = lines;
	    data.numJuniorDevs = numJuniorDevs;
	    data.globalMultiplier = globalMultiplier;
	    data.programPoints = programPoints;
	    data.numPrograms = numPrograms;
	    data.betterIDELevel = betterIDELevel;
	    data.ergonomicKeyboard = ergonomicKeyboard;
	    data.lifetimeProgramPoints = lifetimeProgramPoints;
	    data.startupCapital = startupCapital;
	    data.numSeniorDevs = numSeniorDevs;
	    data.unlockedSeniorDevs = unlockedSeniorDevs;
	    data.saveVersion = SAVE_VERSION;
	    data.lifetimeStartupCapital = lifetimeStartupCapital;
	    data.officeRented = officeRented;
		data.unlockedAiServerFarm = unlockedAiServerFarm;
		data.automatedProgramProgress = automatedProgramProgress;
		data.focusAiModeEnabled = focusAiModeEnabled;
		data.buildAiProgress = buildAiProgress;
		data.numAI = numAI;
		data.ideAiIntegrationUnlocked = ideAiIntegrationUnlocked;


	    return data;
	}
	
	public void loadFromSaveData(SaveData data) {
		if (data.saveVersion < SAVE_VERSION) {
			migrateOlderSaves(data);
			data.saveVersion = SAVE_VERSION;
		}
	    lines = data.lines;
	    numJuniorDevs = data.numJuniorDevs;
	    globalMultiplier = data.globalMultiplier;
	    programPoints = data.programPoints;
	    numPrograms = data.numPrograms;
	    betterIDELevel = data.betterIDELevel;
	    ergonomicKeyboard = data.ergonomicKeyboard;
	    lifetimeProgramPoints = data.lifetimeProgramPoints;
	    startupCapital = data.startupCapital;
	    numSeniorDevs = data.numSeniorDevs;
	    unlockedSeniorDevs = data.unlockedSeniorDevs;
	    lifetimeStartupCapital = data.lifetimeStartupCapital;
	    officeRented = data.officeRented;
		unlockedAiServerFarm = data.unlockedAiServerFarm;
		automatedProgramProgress = data.automatedProgramProgress;
		focusAiModeEnabled = data.focusAiModeEnabled;
		buildAiProgress = data.buildAiProgress;
		numAI = data.numAI;
		ideAiIntegrationUnlocked = data.ideAiIntegrationUnlocked;


	    calculateDerivedValues();
		
		
		
		
	}
	public void loadGame() {
		SaveData data = SaveManager.load();
		
		if(data != null) {
			loadFromSaveData(data);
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
		return programPoints >= betterIDEPrice;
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
		if (programPoints >= 3) {
			programPoints -= 3;
			ergonomicKeyboard = true;
			devsMultiplier *=4;
			
			updateLinesPerSecond();
		}
	}
	
	public void launchStartup() {
		int gainedCapital = calculateStartupCapital();
		
		if (gainedCapital <= 0) {
			return;
		}
		
		startupCapital += gainedCapital;
		lifetimeStartupCapital += gainedCapital;
		
		for (int i = 0; i< gainedCapital; i++) {
			launchStartupPrice = (int) (launchStartupPrice * startupPriceMultiplier + 1);
		}
		
		lines = 0;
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
		officeRented = false;
		globalMultiplier =1;
		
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
	
	public void purchaseUnlockSeniorDevs() {
		if (startupCapital >= 1) {
			startupCapital -= 1;
			unlockedSeniorDevs = true;
		}
	}
		
	public void purchaseSeniorDev() {
		if (lines >= seniorDevPrice) {
			lines -= seniorDevPrice;
			numSeniorDevs += 1;
			seniorDevPrice *= 2;
			updateLinesPerSecond();
		}
	}
	
	public void calculateJuniorDevPrice() {
		devPrice = 10;
		for (int i=0; i < numJuniorDevs; i++) {
			devPrice = (int) (devPrice * 1.12);
		}
	}
	
	public void calculateSeniorDevPrice() {
		seniorDevPrice = 500;
		for (int i=0; i < numSeniorDevs; i++) {
			seniorDevPrice = 2* seniorDevPrice;
		}
	}
	
	public void calculateBetterIDEPrice() {
		betterIDEPrice = 1;
		betterIDETruePrice = 1;
		for (int i=0; i < betterIDELevel; i++) {
			betterIDETruePrice *= 1.5;
			betterIDEPrice = (int) betterIDETruePrice;
		}
	}
	
	private void calculateCreateProgramPrice() {
		createProgramPrice = 1000;
	
		for (int i = 0; i < lifetimeProgramPoints; i++) {
			createProgramPrice *= PROGRAM_PRICE_MULTIPLIER;
		}
	}
	
	private void calculateDevsMultiplier() {
		devsMultiplier = 1;
		for (int i = 0; i < betterIDELevel; i++) {
			devsMultiplier *= 1.5;
		}
		if (ergonomicKeyboard) { 
			devsMultiplier *=4;
		}
	}
	
	private void calculateLaunchStartupPrice() {
		launchStartupPrice = 10;
		for (int i=0; i < lifetimeStartupCapital; i++) {
			launchStartupPrice = (int) (launchStartupPrice * startupPriceMultiplier + 1);
		}
	}
	
	public void calculateDerivedValues() {
		calculateJuniorDevPrice();
		calculateSeniorDevPrice();
		calculateBetterIDEPrice();
		calculateCreateProgramPrice();
		calculateDevsMultiplier();
		calculateLaunchStartupPrice();
		
		updateLinesPerSecond();
	}
	
	public void migrateOlderSaves(SaveData data) {
	    if (data.saveVersion < 2) {
	        data.lifetimeStartupCapital = data.startupCapital;

	        if (data.unlockedSeniorDevs) {
	            data.lifetimeStartupCapital++;
	        }
	    }
	}
	
	public void rentOffice() {
		if (programPoints >= 4 && !officeRented) {
			officeRented = true;
			globalMultiplier *=4;
			programPoints -= 4;
			updateLinesPerSecond();
		}
	}
	
	
	public void buyMaxJuniorDevs() {
		while (lines >= devPrice) {
			hireDev();
		}
	}
	
	
	public void buyMaxSeniorDevs() {
		while (lines >= seniorDevPrice) {
			purchaseSeniorDev();
		}
	}

	public double calculateAiProgressPerSecond() {
		double juniorProgress = juniorDevAiContribution * numJuniorDevs;
		double seniorProgress = seniorDevAiContribution * numSeniorDevs;

		if (ideAiIntegrationUnlocked) {
			juniorProgress *= devsMultiplier;
		}

		return juniorProgress + seniorProgress;
	}

	public double calculateProgramProgressPerSecond() {
        return numAI;
	}


	public void purchaseAiServerFarm() {
		if (!unlockedAiServerFarm) {
			if (startupCapital >= 3) {
				unlockedAiServerFarm = true;
				startupCapital -= 3;
			}
		}
	}

	public void toggleAiMode() {
		if (focusAiModeEnabled) {
			focusAiModeEnabled = false;

		} else {
			focusAiModeEnabled = true;
		}
	}

	public void purchaseIdeAiIntegration() {
		if (startupCapital >= 3) {
			startupCapital -=3;
			ideAiIntegrationUnlocked = true;
		}
	}
}

