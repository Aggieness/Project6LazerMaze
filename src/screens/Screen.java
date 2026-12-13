package screens;

import core.DrawingSurface;

/** The class that contains the characteristics all screens have.
 *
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
	public abstract void setup();
	
	/**
	 * Draws this screen to the DrawingSurface. Overrides draw from PApplet
	 */
	public abstract void draw();
	
	/**
	 * Called when the mouse is pressed. Overrides mousePressed from PApplet
	 */
	public abstract void mousePressed();

}
