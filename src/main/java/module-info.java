/**
 * 
 */
/**
 * 
 */
module IdleGame {
	requires java.desktop;
	requires com.google.gson;
	
	opens idlegame.save to com.google.gson;
}