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

    Button[][] buttons;
    Button menuButton;
    PImage image;

    public LevelScreen(DrawingSurface surface) {
        super(surface);
    }
    public void setup() {
        this.buttons = new Button[4][4];


        int size = 60;
        int mult = 120 + size / 5;


        this.menuButton = new Button(250, 650, 100, 50, "Menu", 30);

        for (int r = 0; r < buttons.length; r++) {
            for (int c = 0; c < buttons[r].length; c++) {
                String num = levelNum(r, c) + "";
                buttons[r][c] = new Button((mult - size) + mult * c, 150 + mult * r, size, size, num, size - 30);
                buttons[r][c].setColor(255);
            }
        }

        image = surface.loadImage("img/levels.png");
    }

    public void draw() {
        surface.image(image, 0,0);
        menuButton.draw(surface);
        for (Button[] buttons1 : buttons){
            for (Button button : buttons1) {
                button.draw(surface);
            }
        }

    }

    private int levelNum(int r, int c){
        return c + 1 + buttons[0].length * r;
    }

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
}
