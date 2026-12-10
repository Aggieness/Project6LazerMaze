package screens;

import core.DrawingSurface;
import processing.core.PApplet;


/** The class that contains the characteristics all screens have. 
 * @author
 * @version
 */
public abstract class Screen{

	public static final int SCREEN_WIDTH=600, SCREEN_HEIGHT=750;
	protected final DrawingSurface surface;
	
	/**
	 * Creates a new screen of width width, height height, and on DrawingSurface surface
	 * @param surface the DrawingSurface to draw on
	 */
	public Screen(DrawingSurface surface) {
		this.surface = surface;
	}
	
	/**
	 * Overrides setup from PApplet. Initializes all settings
	 */
	public void setup() {
	}
	
	/**
	 * Draws this screen to the DrawingSurface. Overrides draw from PApplet
	 */
	public void draw() {
	}
	
	/**
	 * Called when the mouse is pressed. Overrides mousePressed from PApplet
	 */
	public void mousePressed() {
		
	}

	/**
	 * Called when any key is pressed, overrides keyPressed from PApplet in Screen
	 */
	public void keyPressed(){

	}

	/**
	 * Called when any key is released, overrides keyReleased from PApplet in Screen
	 */
	public void keyRelease(){

	}

	/**
	 * Called when the mouse is moved. Overrides mouseMoved from PApplet
	 */
	public void mouseMoved() {
		
	}
	
	/**
	 * Is called when the mouse is moved while pressed.  Overrides mouseDragged from PApplet
	 */
	public void mouseDragged() {
		
	}
	
	/**
	 * called when the mouse is released.  Overrides mouseReleased from PApplet
	 */
	public void mouseReleased() {
		
	}
	
	/**
	 * Called when a key is first pressed down (but not called continually after).
	 * Use DrawingSurface's isPressed() method to know if a key is held down.
	 */
	public void initialKeyPressed(int keyCode) {
		
	}
	
	/**
	 * Called when this screen is switched to.
	 */
	public void switchedTo() {
		
	}
	
	
	
}
