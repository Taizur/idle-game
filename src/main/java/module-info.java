/**
 * 
 */
/**
 * 
 */
module IdleGame {
	requires java.desktop;
	requires com.google.gson;
	
	opens main.java.idlegame.save to com.google.gson;
}