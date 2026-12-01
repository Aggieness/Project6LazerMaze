package core;

import components.Component;

public class World {

    private Component[][] grid;
    private int cellSize;
    private int width, height;
    public static final int WALL=0, PLANAR_MIRROR=1, CURVED_MIRROR=2, LASER=3;

    public World(int x, int y, int cellSize) {
        grid = new Component[y][x];
        this.cellSize = cellSize;
        width = x;
        height = y;
    }

    public World(int cellSize){
        grid = new Component[10][10];
        this.cellSize = cellSize;
        width = 10;
        height = 10;
    }

    public void addComponent (int type, int x, int y){

//        grid[y][x] = switch (type) ->
//        ;
    }
}
