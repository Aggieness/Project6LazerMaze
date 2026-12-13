package screens;

import core.DrawingSurface;
import core.World;
import processing.core.PVector;

import java.awt.*;


/** Extends Screen.
 */
public class GameScreen extends Screen {

	private Button backMenuButton, nextLevelButton, backLevelButton, resetButton;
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
		backMenuButton = new Button((float) surface.width /2 - 155, (float) surface.height /2 + 45, 150, 40, "Back to Menu", 20);
		nextLevelButton = new Button((double) surface.width/2 - 75, (double)surface.height/2 - 15, 150, 40, "Next Level", 20);
		backLevelButton = new Button(50, 710, 150, 40, "Back to Levels", 20);
		backLevelButton.setColor(0);
		resetButton = new Button(4 * World.CELL_SIZE + 5, 8 * World.CELL_SIZE + 10, 2 * World.CELL_SIZE - 10, World.CELL_SIZE - 20, "Reset Level", 20);
		resetButton.setColor(0);
		thisWorld = new World("src/levels/level1.txt");
	}

	/**
	 * Resets this screen back to its initial state. 
	 */
	public void reset() {
		setLevel(thisLevel);
	}

	/**
	 *
	 * @param level level number
	 * @throws IllegalArgumentException if the level is out of bounds
	 */
	public void setLevel(int level) throws IllegalArgumentException{
		if (level < 0 || level > 16){
			throw new IllegalArgumentException("Level must be greater than 0 and less than 16");
		}
		thisLevel = level;
		thisWorld = new World("src/levels/level" + level + ".txt");
		backLevelButton.moveTo(new PVector(450, 710));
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
			thisWorld.draw(surface);
			backLevelButton.draw(surface);
			resetButton.draw(surface);
		}
		else{

			surface.stroke(0);
			surface.fill(138, 186, 151, 10);
			surface.rect((float) surface.width /2 - 200, (float) surface.height /2 - 100, 400, 200);
			nextLevelButton.draw(surface);
			backLevelButton.moveTo(new PVector((float) surface.width /2 + 5, (float) surface.height /2  + 45));
			backLevelButton.draw(surface);
			backMenuButton.draw(surface);
			surface.textSize(30);
			surface.text("You passed level " + thisLevel + "!", 300, 320);
			surface.setLevelDone(thisLevel);
		}
	}

	/**
	 * From PApplet, runs everytime the mouse is pressed
	 */
	public void mousePressed() {
		if (thisWorld.win) {
			if (backMenuButton.contains(surface.mouseX, surface.mouseY)) {
				surface.switchScreen(ScreenSwitcher.MENU_SCREEN);
			} else if (nextLevelButton.contains(surface.mouseX, surface.mouseY)) {
				setLevel(thisLevel % 16 + 1);
			}
		}
		if(backLevelButton.contains(surface.mouseX, surface.mouseY)) surface.switchScreen(ScreenSwitcher.LEVEL_SCREEN);
		if (resetButton.contains(surface.mouseX, surface.mouseY)) reset();
		thisWorld.mouseClicked(surface.mouseX, surface.mouseY);
	}


}