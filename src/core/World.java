package core;

import components.*;
import light.Ray;
import processing.core.PApplet;
import processing.core.PVector;
import screens.Screen;

import java.util.ArrayList;
import java.util.HashMap;

public class World {

    private HashMap<Integer, Component> components;
    private ArrayList<LightSource> lightSources;
    public static final int CELL_SIZE=50;
    public static final int WIDTH=Screen.SCREEN_WIDTH / CELL_SIZE,
                            HEIGHT=Screen.SCREEN_HEIGHT / CELL_SIZE;
    public static final int WALL=0, PLANAR_MIRROR=1, CURVED_MIRROR=2, LASER=3;

    /**
     *
     */
    public World(){
        lightSources = new ArrayList<>();
        components = new HashMap<>();
    }

    /**
     *
     * @param x x value of the point
     * @param y y value of the point
     * @return the component in the cell containing the point
     * @exception IllegalArgumentException the position is out of bounds or there is no component in that grid cell
     */
    public Component getComponent(float x, float y) {
        if (isOutOfBounds(x, y)){
            throw new IllegalArgumentException("Position out of bounds");
        }

        int code = (int) ((WIDTH * y + x) / CELL_SIZE);
        Component c = components.get(code);
        if (c == null){
            throw new IllegalArgumentException("No component in this grid cell");
        }
        return c;
    }

    /**
     *
     * @param type type of component (0=WALL, 1=PLANAR_MIRROR, 2=CURVED_MIRROR, 3=LASER)
     * @param x x-coordinate of the component
     * @param y y-coordinate of the component
     * @throws IllegalArgumentException the type is not defined, the position is out of bounds, or there is already
     * a component in that position
     */
    public void addComponent(int type, float x, float y) throws IllegalArgumentException{
        if (isOutOfBounds(x, y)){
            throw new IllegalArgumentException("Position out of bounds");
        }

        Component c = switch (type) {
            case WALL -> new Wall(x, y);
            case PLANAR_MIRROR -> new PlanarMirror(x, y);
            case CURVED_MIRROR -> new CurvedMirror(x, y);
            case LASER -> {
                LightSource laser = new Laser(x, y, new PVector(1, 0));
                if (!lightSources.contains(laser)) {
                    lightSources.add(laser);
                }
                yield laser;
            }
            default -> throw new IllegalArgumentException("Not a defined type!");
        };

        if (components.containsKey(c.fakeHashCode())){
            throw new IllegalArgumentException("Already a component in that grid cell");
        }

        components.put(c.fakeHashCode(), c);
    }

    private boolean isOutOfBounds(float x, float y){
        return x < 0 || y < 0 || x > WIDTH * CELL_SIZE || y > HEIGHT * CELL_SIZE;
    }


    public void draw(PApplet surface){
        //drawing

        for (Component c : components.values()){
            c.draw(surface);
        }

        for (LightSource ls : lightSources){
            for (Ray ray : ls.getRays()) {
                ray.draw(surface);

                for (Component c : components.values()) {
                    if (c != null && c.hasCollided(ray.getHead())) {
                        c.collision(ray);
                    }
                }
            }

        }
    }
}
