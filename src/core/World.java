package core;

import components.*;
import light.Ray;
import processing.core.PApplet;
import processing.core.PVector;
import screens.Screen;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class World {

    private HashMap<Integer, Component> components;
    private ArrayList<LightSource> lightSources;
    private HashMap<Character, Integer> inventoryMap;
    public static final int CELL_SIZE=50;
    public static final int WIDTH=Screen.SCREEN_WIDTH / CELL_SIZE;
    public static final int HEIGHT=Screen.SCREEN_HEIGHT / CELL_SIZE;
    public static final int WALL=0, PLANAR_MIRROR=1, CURVED_MIRROR=2, LASER=3;

    /**
     *
     */
    public World(String pathName) throws IllegalArgumentException{
        lightSources = new ArrayList<>();
        components = new HashMap<>();
        inventoryMap = new HashMap<>();

        try{
            Scanner scanner = new Scanner(new File(pathName));

            String nextLine = scanner.nextLine();

            if (!pathName.contains(nextLine)){
                throw new IllegalArgumentException("File must start with the filename");
            }

            do {
                nextLine = scanner.nextLine();
            } while (nextLine.isEmpty() || nextLine.startsWith("#"));

            int y = 0;

            while (!(nextLine.isEmpty() || nextLine.startsWith("#"))) {
                char[] mapLine = nextLine.toCharArray();

                for (int x = 0; x < mapLine.length; x++) {
                    if (mapLine[x] == 'W'){
                        Wall wall = new Wall(x * CELL_SIZE, y * CELL_SIZE);
                        components.put(wall.fakeHashCode(), wall);
                    } else if (mapLine[x] == 'G'){
                        Goal goal = new Goal(x * CELL_SIZE, y * CELL_SIZE);
                        components.put(goal.fakeHashCode(), goal);
                    }
                }

                y++;
                nextLine = scanner.nextLine();
            }

            while (nextLine.isEmpty() || nextLine.startsWith("#")) {
                nextLine = scanner.nextLine();
            }

            while (!(nextLine.isEmpty() || nextLine.startsWith("#"))) {
                String[] line = nextLine.split(" ");

                if (line[0].startsWith("L")) {
                    int myX = Integer.parseInt(line[1]);
                    int myY = Integer.parseInt(line[2]);
                    int myDir = Integer.parseInt(line[3]);

                    Laser laser = new Laser(myX * CELL_SIZE, myY * CELL_SIZE, PVector.fromAngle((float) Math.toRadians(myDir)));
                    components.put(laser.fakeHashCode(), laser);
                } else if (line[0].startsWith("P")) {
                    int myX = Integer.parseInt(line[1]);
                    int myY = Integer.parseInt(line[2]);
                    int myDir = Integer.parseInt(line[3]);

                    PlanarMirror pm = new PlanarMirror(myX * CELL_SIZE, myY * CELL_SIZE);
                    components.put(pm.fakeHashCode(), pm);
                }

                nextLine = scanner.nextLine();
            }

            while (nextLine.isEmpty() || nextLine.startsWith("#")) {
                nextLine = scanner.nextLine();
            }

            while (!(nextLine.isEmpty() || nextLine.startsWith("#"))) {
                String[] line = nextLine.split(" ");
                inventoryMap.put(line[0].charAt(0), Integer.parseInt(line[1]));
                if (scanner.hasNext()) {
                    nextLine = scanner.nextLine();
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("scanner error: " + e.getMessage());
        } catch (NoSuchElementException e){
            System.out.println("Poorly written file class");
        }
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
