package idlegame.save;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;

public class SaveManager {
	private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();
	private static final String SAVE_FILE = "save.json";
	
	public static String convertToJson(SaveData data) {
		return gson.toJson(data);
	}
	
	public static void save(SaveData data) {
		try (FileWriter writer = new FileWriter(SAVE_FILE)) {
			gson.toJson(data, writer);
		} catch(IOException e) {
			System.out.println("Could not save game.");
			e.printStackTrace();
		}
	}
	
	public static SaveData load() {
		File saveFile = new File(SAVE_FILE);
		
		if(!saveFile.exists()) {
			System.out.println("No save file found. Starting new game.");
			return null;
		}
		
		try(FileReader reader = new FileReader(SAVE_FILE)) {
			return gson.fromJson(reader, SaveData.class);
		} catch (IOException e) {
			System.out.println("Could not load game.");
			e.printStackTrace();
			return null;
		}
	}
}
