package core;
import processing.core.PApplet;
import screens.GameScreen;
import screens.MenuScreen;
import screens.Screen;
import screens.ScreenSwitcher;

import java.awt.*;
import java.util.ArrayList;

/**
 * @author
 * @version
 */
public class DrawingSurface extends PApplet implements ScreenSwitcher {

	private Screen activeScreen;
	private ArrayList<Screen> screens;

	public DrawingSurface() {
		screens = new ArrayList<>();
		MenuScreen menuScreen = new MenuScreen(this);
		GameScreen gameScreen = new GameScreen(this);
		screens.add(menuScreen);
		screens.add(gameScreen);
		activeScreen = screens.getFirst();
	}

	public void settings() {
		size(800, 600);
	}

	public void setup() {
		windowResizable(false);
		for (Screen s : screens)
			s.setup();

	}


	public void draw() {
		activeScreen.draw();
	}


	@Override
	/** This method allows the screen to switch between different active screens.
	 *
	 * @param i the index to which to switch the screen to
	 */
	public void switchScreen(int i) {
		activeScreen = screens.get(i);
		activeScreen.switchedTo();
	}

	/**
	 * Calls the PApplet use the active screen's mousePressed (overrides)
	 */
	public void mousePressed(){
		activeScreen.mousePressed();
	}
}

