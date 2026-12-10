package screens;

import core.DrawingSurface;
import core.World;

import java.awt.*;


/** Extends Screen.
 * @author Agnes Ko
 * @version 5/25/2026
 */
public class GameScreen extends Screen {

	Button backMenuButton;
	World thisWorld;

	/**
	 * Creates an GameScreen. The constructor initializes all arrays and buttons
	 * @param surface the DrawingSurface to draw on
	 */
	public GameScreen(DrawingSurface surface) {
		super(surface);
	}

	// The statements in the setup() function
	// execute once when the program begins
	/**
	 * Initializes all objects, settings, and fonts.
	 */
	public void setup() {
		this.backMenuButton = new Button(575, 545, 150, 50, "Back to Menu", 20);
		backMenuButton.setColor(200);
		thisWorld = new World("src/levels/test.txt");
	}

	/**
	 * Resets this screen back to its initial state. 
	 */
	public void reset() {

	}

	public void setLevel(int level) throws IllegalArgumentException{
		if (level < 0){
			throw new IllegalArgumentException("Level must be greater than 0");
		}
		thisWorld = new World("src/levels/level" + level + ".txt");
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
		backMenuButton.draw(surface);
//		surface.stroke(0, 200, 255);
//		surface.circle(100,50,100);
//		surface.text("This is the GameScreen", 400, 300);
		thisWorld.draw(surface);
	}

	/**
	 * From PApplet, runs everytime the mouse is pressed
	 */
	public void mousePressed() {
		if(backMenuButton.contains(surface.mouseX, surface.mouseY)){
			surface.switchScreen(ScreenSwitcher.MENU_SCREEN);
		}

		thisWorld.checkComponentClicked(surface.mouseX, surface.mouseY);
	}

	/**
	 *
	 */

}