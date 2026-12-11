package screens;

import core.DrawingSurface;
import processing.core.PImage;

public class InfoScreen extends Screen{

    Button menuButton;
    PImage image;


    /**
     * Creates a new screen of width width, height height, and on DrawingSurface surface
     *
     * @param surface the DrawingSurface to draw on
     */
    public InfoScreen(DrawingSurface surface) {
        super(surface);
    }

    public void setup(){
        this.menuButton = new Button(20, 20, 100, 40, "Menu", 30);
//        this.image = surface.loadImage("img/info.png");
    }

    public void draw(){
//        surface.image(image, 0, 0);
        menuButton.draw(surface);
    }

    public void mousePressed(){
        if (menuButton.contains(surface.mouseX, surface.mouseY)){
            surface.switchScreen(ScreenSwitcher.MENU_SCREEN);
        }
    }
}
