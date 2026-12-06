package screens;

import core.DrawingSurface;
import core.World;
import processing.core.PImage;

public class LevelScreen extends Screen {


    /**
     * Creates a new screen of width width, height height, and on DrawingSurface surface
     *
     * @param surface the DrawingSurface to draw on
     */

    Button one;
    PImage image;

    public LevelScreen(DrawingSurface surface) {
        super(surface);
    }
    public void setup() {
        this.one = new Button(50, 200, 50, 50, "1", 20);
        this.one.setColor(255);
        image = surface.loadImage("img/levels.png");

    }

    public void draw() {
        surface.image(image, 0,0);
        one.draw(surface);

    }

    public void mousePressed() {
        if(one.contains(surface.mouseX, surface.mouseY)){
            surface.switchScreen(ScreenSwitcher.GAME_SCREEN);
        }
    }
}
