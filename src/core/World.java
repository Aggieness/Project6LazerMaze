package core;

import components.*;
import light.Ray;

import java.util.ArrayList;

public class World {

    private Component[][] grid;
    private ArrayList<Ray> light;
    private int cellSize;
    private int width, height;
    public static final int WALL=0, PLANAR_MIRROR=1, CURVED_MIRROR=2, LASER=3;

    public World(int width, int height, int cellSize) {
        grid = new Component[height][width];
        light = new ArrayList<>();
        this.cellSize = cellSize;
        this.width = width;
        this.height = height;
    }

    public World(int cellSize){
        grid = new Component[10][10];
        light = new ArrayList<>();
        this.cellSize = cellSize;
        width = 10;
        height = 10;
    }

    /**
     *
     * @param x x value of the point
     * @param y y value of the point
     * @return the component in the cell containing the point
     */
    public Component getComponent(float x, float y) {
        int worldX = (int)(x / cellSize);
        int worldY = (int)(y / cellSize);
        return grid[worldY][worldX];
    }

    public void addComponent(int type, int x, int y){
        grid[y][x] = switch (type) {
            case WALL -> new Wall(x, y);
            case PLANAR_MIRROR -> new PlanarMirror(x, y);
            case CURVED_MIRROR -> new CurvedMirror(x, y);
            case LASER -> new Laser(x, y);
            default -> throw new IllegalArgumentException("Not a defined type!");
        };
    }
}
