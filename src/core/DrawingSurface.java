package core;
import processing.core.PApplet;
import screens.*;

import java.awt.*;
import java.util.ArrayList;

/**
 * @author
 * @version
 */
public class DrawingSurface extends PApplet implements ScreenSwitcher {

	private Screen activeScreen;
	private Screen[] screens;

	public DrawingSurface() {
		screens = new Screen[5];

		screens[0] = new MenuScreen(this);
		screens[1] = new LevelScreen(this);
		screens[2] = new GameScreen(this);
		screens[3] = new SandboxScreen(this);
		screens[4] = new InfoScreen(this);

		activeScreen = screens[0];
	}

	public void settings() {
		size(600, 750);
	}

	public void setup() {
		windowResizable(false);
		for (Screen s : screens)
			s.setup();
	}

	public void draw() {
		activeScreen.draw();
	}

	/**
	 * This method allows the screen to switch between different active screens.
	 *
	 * @param i the index to which to switch the screen to
	 */
	@Override
	public void switchScreen(int i) {
		activeScreen = screens[i];
		activeScreen.switchedTo();
	}

	public void switchScreen(int i, int level){
		switchScreen(i);
		if (activeScreen instanceof GameScreen gameScreen){
			gameScreen.setLevel(level);
		}
	}

	/**
	 * Calls the PApplet use the active screen's mousePressed (overrides)
	 */
	public void mousePressed(){
		activeScreen.mousePressed();
	}

}

