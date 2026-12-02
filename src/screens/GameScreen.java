package screens;

import core.DrawingSurface;
import java.awt.*;


/** Is the main game screen with the planets and player. Extends Screen.
 * @author Agnes Ko
 * @version 5/25/2026
 */
public class GameScreen extends Screen {

	Button b; //Will's test button

	/**
	 * Creates an GameScreen. The constructor initializes all arrays and buttons
	 * @param surface the DrawingSurface to draw on
	 */
	public GameScreen(DrawingSurface surface) {
		super(surface);
		this.b = new Button(50, 200, 150, 50, "hello it's will", 20);
		b.setColor(200);
	}


	/**
	 * Resets this screen back to its initial state. 
	 */
	public void reset() {

	}

	// The statements in the setup() function 
	// execute once when the program begins
	/**
	 * Initializes all objects, settings, and fonts.
	 */
	public void setup() {
	}

	// The statements in draw() are executed until the 
	// program is stopped. Each statement is executed in 
	// sequence and after the last line is read, the first 
	// line is executed again.
	/**
	 * Draws all objects to the screen. Additionally, handles all interactions between the player and other object, 
	 * and draws the minimap and text. Overrides draw from PApplet
	 */
	public void draw() {
		surface.background(255,255,255);
		b.draw(surface);
		surface.stroke(0, 200, 255);
		surface.circle(100,50,100);
		surface.text("This is the GameScreen", 400, 300);
	}
	
}