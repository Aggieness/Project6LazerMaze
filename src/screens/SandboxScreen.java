package screens;

import components.CurvedMirror;
import components.LightSource;
import components.PlanarMirror;
import components.Wall;
import core.DrawingSurface;
import core.World;


/** Extends Screen.
 * @author Agnes Ko
 * @version 5/25/2026
 */
public class SandboxScreen extends Screen {

	Button backMenuButton;
	Button saveButton;
	Button resetButton;
	World thisWorld;

	/**
	 * Creates an GameScreen. The constructor initializes all arrays and buttons
	 * @param surface the DrawingSurface to draw on
	 */
	public SandboxScreen(DrawingSurface surface) {
		super(surface);
	}

	// The statements in the setup() function
	// execute once when the program begins
	/**
	 * Initializes all objects, settings, and fonts.
	 */
	public void setup() {
		this.backMenuButton = new Button(4 * World.CELL_SIZE + 5, 9 * World.CELL_SIZE + 10, 2 * World.CELL_SIZE - 10, World.CELL_SIZE - 20, "Back to Menu", 20);
		backMenuButton.setColor(200);
		saveButton = new Button(6 * World.CELL_SIZE + 5, 8 * World.CELL_SIZE + 10, 2 * World.CELL_SIZE - 10, World.CELL_SIZE - 20, "Save Level", 20);
		saveButton.setColor(0);
		resetButton = new Button(4 * World.CELL_SIZE + 5, 8 * World.CELL_SIZE + 10, 2 * World.CELL_SIZE - 10, World.CELL_SIZE - 20, "Reset Sandbox", 20);
		resetButton.setColor(0);
		thisWorld = new World("src/levels/sandbox.txt");

	}

	/**
	 * Resets this screen back to its initial state. 
	 */
	public void reset() {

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
		saveButton.draw(surface);
		resetButton.draw(surface);
		thisWorld.draw(surface);

	}

	public void mousePressed() {
		if(backMenuButton.contains(surface.mouseX, surface.mouseY)) {
			surface.switchScreen(ScreenSwitcher.MENU_SCREEN);
		} else if(saveButton.contains(surface.mouseX, surface.mouseY)) {
			saveLevel();
		} else if(resetButton.contains(surface.mouseX, surface.mouseY)) {
			setup();
		}
		thisWorld.checkComponentClicked(surface.mouseX, surface.mouseY);
	}

	public void saveLevel() {

	}
	
}