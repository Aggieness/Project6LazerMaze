package screens;

import core.DrawingSurface;
import processing.core.PImage;

public class InfoScreen extends Screen{

    private Button menuButton;
    private PImage image;

    /**
     * Creates a new screen of width width, height height, and on DrawingSurface surface
     *
     * @param surface the DrawingSurface to draw on
     */
    public InfoScreen(DrawingSurface surface) {
        super(surface);
    }

    /**
     * sets up the screen
     */
    public void setup(){
        this.menuButton = new Button(439, 671, 135, 55, "", 30, false);
        this.image = surface.loadImage("img/info.png");
    }

    /**
     * draws the screen
     */
    public void draw(){
        surface.image(image, 0, 0);
    }

    /**
     * runs everytime the mouse is pressed
     */
    public void mousePressed(){
        if (menuButton.contains(surface.mouseX, surface.mouseY)){
            surface.switchScreen(ScreenSwitcher.MENU_SCREEN);
        }
    }
}
