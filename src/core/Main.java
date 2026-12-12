package core;

import processing.core.PApplet;

/**
 * The main class that is run.
 */
public class Main {
	void main() {
		DrawingSurface drawing = new DrawingSurface();
		PApplet.runSketch(new String[]{""}, drawing);
	}
}