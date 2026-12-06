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
        this.sandboxButton = new Button(218, 350, 180, 72, "", 32);
        this.gameButton = new Button(445, 350, 135, 72, "", 32);
        image = surface.loadImage("img/mainScreen.png");
    }

    public void draw() {
        //surface.background(0,0,0);
        surface.image(image, 0, 0);
        gameButton.draw(surface);
        sandboxButton.draw(surface);
        //surface.text("This is the MenuScreen", 400, 300);
    }

    public void mousePressed() {
        System.out.println(surface.mouseX + ", " + surface.mouseY);
        if(gameButton.contains(surface.mouseX, surface.mouseY)){
            surface.switchScreen(ScreenSwitcher.LEVEL_SCREEN);
        }
        if(sandboxButton.contains(surface.mouseX, surface.mouseY)){
            surface.switchScreen(ScreenSwitcher.SANDBOX_SCREEN);
        }

    }
}
