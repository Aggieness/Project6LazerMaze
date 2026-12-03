package screens;
import core.DrawingSurface;

public class MenuScreen extends Screen{
    /**
     * Creates a new screen of width width, height height, and on DrawingSurface surface
     *
     * @param surface the DrawingSurface to draw on
     */

    Button gameButton, sandboxButton, infoButton;

    public MenuScreen(DrawingSurface surface) {
        super(surface);

    }

    public void setup() {
        this.gameButton = new Button(250, 200, 300, 50, "Lazer Maze Game", 32);

    }

    public void draw() {
        surface.background(0,0,0);
        gameButton.draw(surface);
        surface.text("This is the MenuScreen", 400, 300);
    }

    public void mousePressed() {
        //System.out.println("Clicked");
        if(gameButton.contains(surface.mouseX, surface.mouseY)){
            surface.switchScreen(ScreenSwitcher.GAME_SCREEN);
        }
    }
}
