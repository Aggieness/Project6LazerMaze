package screens;
import core.DrawingSurface;
import processing.core.PImage;

public class MenuScreen extends Screen{
    /**
     * Creates a new screen of width width, height height, and on DrawingSurface surface
     *
     * @param surface the DrawingSurface to draw on
     */

    Button gameButton, sandboxButton, infoButton;
    PImage image;

    public MenuScreen(DrawingSurface surface) {
        super(surface);

    }

    public void setup() {
        this.sandboxButton = new Button(133, 445, 180, 70, "", 32, false);
        this.gameButton = new Button(318, 445, 135, 70, "", 32, false);
        this.infoButton = new Button(475, 665, 88, 45, "", 32, false);
        image = surface.loadImage("img/mainScreen.png");
    }

    public void draw() {
        surface.image(image, 0, 0);
    }

    public void mousePressed() {
        System.out.println(surface.mouseX + ", " + surface.mouseY);

        if(gameButton.contains(surface.mouseX, surface.mouseY)){
            surface.switchScreen(ScreenSwitcher.LEVEL_SCREEN);
        } else if(sandboxButton.contains(surface.mouseX, surface.mouseY)){
            surface.switchScreen(ScreenSwitcher.SANDBOX_SCREEN);
        } else if (infoButton.contains(surface.mouseX, surface.mouseY)){
            surface.switchScreen(ScreenSwitcher.INFO_SCREEN);
        }

    }
}
