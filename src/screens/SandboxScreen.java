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
	World thisWorld;
	Wall wall;
	PlanarMirror planarMirror;
	CurvedMirror curvedMirror;
	LightSource lightSource;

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
		this.backMenuButton = new Button(10, 550, 150, 50, "Back to Menu", 20);
		backMenuButton.setColor(200);
		thisWorld = new World("src/levels/sandbox.txt");

		//testing components
		wall = new Wall(50, 50);
		planarMirror = new PlanarMirror(50, 100);
		curvedMirror = new CurvedMirror(100, 100);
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
		surface.stroke(0);
		surface.text("This is the Sandbox Screen", 400, 350);
		surface.textSize(24);
		surface.text("Drawing out the components", 400, 20);

		thisWorld.draw(surface);


//		//fake grid
//		for (int x = 0; x <= surface.width; x += World.CELL_SIZE) {
//			surface.line(x, 50, x, surface.height);                   // vertical lines
//		}
//		for (int y = 50; y <= surface.height; y += World.CELL_SIZE) {
//			surface.line(0, y, surface.width, y);                    // horizontal lines
//		}

		//drawing components
//		wall.draw(surface);
//		planarMirror.draw(surface);
//		curvedMirror.draw(surface);

	}

	public void mousePressed() {
		if(backMenuButton.contains(surface.mouseX, surface.mouseY)){
			surface.switchScreen(ScreenSwitcher.MENU_SCREEN);
		}
	}
	
}