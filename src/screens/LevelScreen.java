package screens;

import core.DrawingSurface;
import core.World;
import processing.core.PImage;
import processing.core.PVector;

public class LevelScreen extends Screen {

    private Button[][] buttons;
    private Button menuButton;
    private PImage image;
    private boolean allComplete;

    /**
     * Creates a new screen of width width, height height, and on DrawingSurface surface
     *
     * @param surface the DrawingSurface to draw on
     */
    public LevelScreen(DrawingSurface surface) {
        super(surface);
    }

    /**
     * sets up the screen
     */
    public void setup() {
        this.buttons = new Button[4][4];
        allComplete = false;

        int size = 60;
        int mult = 120 + size / 5;

        this.menuButton = new Button(250, 650, 100, 50, "Menu", 30);
        menuButton.setColor(255);

        for (int r = 0; r < buttons.length; r++) {
            for (int c = 0; c < buttons[r].length; c++) {
                String num = levelNum(r, c) + "";
                buttons[r][c] = new Button((mult - size) + mult * c, 150 + mult * r, size, size, num, size - 30);
                buttons[r][c].setColor(255);
            }
        }

        image = surface.loadImage("img/levels.png");
    }

    /**
     * draws the screen
     */
    public void draw() {
        surface.image(image, 0,0);
        menuButton.draw(surface);
        allComplete = true;
        for (Button[] buttons1 : buttons){
            for (Button button : buttons1) {
                button.draw(surface);
                if(allComplete && !button.getFilled()) allComplete = false;
            }
        }

        if(allComplete){
            surface.stroke(0);
            surface.fill(138, 186, 151);
            surface.rect(0, 80, 600, 50);
            surface.textSize(30);
            surface.fill(0);
            surface.text("You passed all the levels! Good Job!!", 300, 115);
        }
    }

    /**
     * returns the level number from a grid cell
     *
     * @param r grid row
     * @param c grid column
     * @return level number
     */
    private int levelNum(int r, int c){
        return c + 1 + buttons[0].length * r;
    }

    /**
     * runs every time the mouse is pressed
     */
    public void mousePressed() {
        if (menuButton.contains(surface.mouseX, surface.mouseY)){
            surface.switchScreen(ScreenSwitcher.MENU_SCREEN);
        }

        for (int r = 0; r < buttons.length; r++) {
            for (int c = 0; c < buttons[r].length; c++) {
                if (buttons[r][c].contains(surface.mouseX, surface.mouseY)){
                    surface.switchScreen(ScreenSwitcher.GAME_SCREEN, levelNum(r, c));
                }
            }
        }
    }

    /**
     * sets the level to completed
     *
     * @param level level number
     */
    public void setLevelDone(int level){
        buttons[(level-1)/4][(level-1)%4].setButtonFillColor(-12020123);
    }
}
