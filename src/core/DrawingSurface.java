package core;
import processing.core.PApplet;
import screens.*;

import java.awt.*;

public class DrawingSurface extends PApplet implements ScreenSwitcher {

	private Screen activeScreen;
	private LevelScreen levelScreen;
	private GameScreen gameScreen;
	private Screen[] screens;

	/**
	 * makes a new drawing surface
	 */
	public DrawingSurface() {
		screens = new Screen[5];
		levelScreen = new LevelScreen(this);
		gameScreen = new GameScreen(this);

		screens[0] = new MenuScreen(this);
		screens[1] = levelScreen;
		screens[2] = gameScreen;
		screens[3] = new SandboxScreen(this);
		screens[4] = new InfoScreen(this);

		activeScreen = screens[0];
	}

	/**
	 * sets the size of the screen
	 */
	public void settings() {
		size(Screen.SCREEN_WIDTH, Screen.SCREEN_HEIGHT);
	}

	/**
	 * sets up the screens
	 */
	public void setup() {
		windowResizable(false);
		for (Screen s : screens) {
			s.setup();
		}
	}

	/**
	 * draws the active screen
	 */
	public void draw() {
		activeScreen.draw();
	}

	/**
	 * This method allows the screen to switch between different active screens.
	 *
	 * @param i the index to switch the screen to
	 */
	@Override
	public void switchScreen(int i) {
		activeScreen = screens[i];
		activeScreen.switchedTo();
	}

	/**
	 * This method allows the screen to switch between different active screens.
	 *
	 * @param i the index to switch the screen to
	 * @param level the level the screen should be on
	 */
	public void switchScreen(int i, int level){
		switchScreen(i);
		gameScreen.setLevel(level);
	}

	/**
	 * Sets the level as done
	 * @param level
	 */
	public void setLevelDone(int level){
		levelScreen.setLevelDone(level);
	}

	/**
	 * Calls the PApplet use the active screen's mousePressed (overrides)
	 */
	public void mousePressed(){
		activeScreen.mousePressed();
	}

}

