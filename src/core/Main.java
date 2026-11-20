package core;

import processing.core.PApplet;


/** The main class that is run.
 * @author
 * @version
 */
public class Main {

	/** Launches the game window
	 * 
	 * @param args command line outputs. 
	 */
	public static void main(String args[]) {
		DrawingSurface drawing = new DrawingSurface();
		PApplet.runSketch(new String[]{""}, drawing);
	}
}
