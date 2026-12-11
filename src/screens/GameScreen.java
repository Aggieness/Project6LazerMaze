package screens;

import core.DrawingSurface;
import core.World;

import java.awt.*;


/** Extends Screen.
 * @author Agnes Ko
 * @version 5/25/2026
 */
public class GameScreen extends Screen {

	private Button backMenuButton, nextLevelButton;
	private World thisWorld;
	private int thisLevel;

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
		backMenuButton = new Button(575, 545, 150, 50, "Back to Menu", 20);
		backMenuButton.setColor(200);
		nextLevelButton = new Button((double) surface.width/2 - 75, (double)surface.height/2 + 25, 150, 50, "Next Level", 20);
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
		thisLevel = level;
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
		if(!thisWorld.win){
			surface.background(255,255,255);
			backMenuButton.draw(surface);
			thisWorld.draw(surface);
		}
		else{
			surface.stroke(0);
			surface.fill(138, 186, 151, 10);
			surface.rect((float) surface.width /2 - 200, (float) surface.height /2 - 100, 400, 200);
			nextLevelButton.draw(surface);
			surface.textSize(30);
			surface.text("You passed level " + thisLevel + "!", 300, 320);
		}
	}

	/**
	 * From PApplet, runs everytime the mouse is pressed
	 */
	public void mousePressed() {
		if(backMenuButton.contains(surface.mouseX, surface.mouseY)) surface.switchScreen(ScreenSwitcher.MENU_SCREEN);
		if(nextLevelButton.contains(surface.mouseX, surface.mouseY)){
			System.out.println(thisLevel + 1);
			setLevel(thisLevel+1);
		}
		thisWorld.checkComponentClicked(surface.mouseX, surface.mouseY);
	}


}