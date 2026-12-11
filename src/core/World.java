package core;

import components.*;
import components.Component;
import light.Ray;
import processing.core.PApplet;
import processing.core.PConstants;
import processing.core.PVector;
import screens.Screen;

import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class World {

    public boolean win;
    private HashMap<Integer, Component> components;
    private HashMap<Integer, Integer> inventoryMap;
    private Component currentComponent, hoveredComponent;
    private PVector availableCellLoc;
    public static final int CELL_SIZE=75;
    public static final int WIDTH=8;
    public static final int HEIGHT=10;
    public static final int WALL=0, PLANAR_MIRROR=1, CURVED_MIRROR=2, LASER=3, GOAL=4, BLOCK = 5, CHECKPOINT = 6;

    /**
     *
     */
    public World(String pathName) throws IllegalArgumentException{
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

                    switch (mapLine[x]) {
                      case 'W' -> {
                          Wall wall = new Wall(x * CELL_SIZE, y * CELL_SIZE);
                          components.put(wall.fakeHashCode(), wall);
                      }
                      case 'G' -> {
                          Goal goal = new Goal(x * CELL_SIZE, y * CELL_SIZE);
                          components.put(goal.fakeHashCode(), goal);
                      }
                      case 'B' -> {
                          Block block = new Block(x * CELL_SIZE, y * CELL_SIZE);
                          components.put(block.fakeHashCode(), block);
                      }
                      case 'H' -> {
                          Checkpoint checkpoint = new Checkpoint(x * CELL_SIZE, y * CELL_SIZE);
                          components.put(checkpoint.fakeHashCode(), checkpoint);
                      }
                    };

                }

                y++;
                nextLine = scanner.nextLine();
            }

            while (nextLine.isEmpty() || nextLine.startsWith("#")) {
                nextLine = scanner.nextLine();
            }

            while (!(nextLine.isEmpty() || nextLine.startsWith("#"))) {
                if(nextLine.startsWith("-")) {
                    nextLine = scanner.nextLine();
                    break;
                }

                String[] compInfo = nextLine.split(" ");

                int compX = Integer.parseInt(compInfo[1]) * CELL_SIZE;
                int compY = Integer.parseInt(compInfo[2]) * CELL_SIZE;
                float angle = (float) Math.toRadians(Integer.parseInt(compInfo[3]));
                boolean rot = Integer.parseInt(compInfo[4]) == 1;

                switch (compInfo[0]){
                    case "L" -> {
                        Laser laser = new Laser(compX, compY, PVector.fromAngle(angle), false, rot);
                        components.put(laser.fakeHashCode(), laser);
                    }
                    case "P" -> {
                        PlanarMirror pm = new PlanarMirror(compX, compY, angle, false, rot);
                        pm.setMovable(true);
                        components.put(pm.fakeHashCode(), pm);
                    }
                    case "C" -> {
                        float sweep = PConstants.PI;
                        CurvedMirror cm = new CurvedMirror(compX, compY, angle, sweep, false, rot);
                        cm.setMovable(true);
                        components.put(cm.fakeHashCode(), cm);
                    }
                    default -> throw new IllegalArgumentException("Incorrect component character used");
                }

                nextLine = scanner.nextLine();
            }

            while (nextLine.isEmpty() || nextLine.startsWith("#")) {
                nextLine = scanner.nextLine();
            }

            while (!(nextLine.isEmpty() || nextLine.startsWith("#"))) {
                String[] line = nextLine.split(" ");

                char type = line[0].charAt(0);
                int num = Integer.parseInt(line[1]);

                //to be added to as we create more types that can be used in the inventory

                int typeInt = typeInt(type);
                if (typeInt < 0){
                    throw new IllegalArgumentException("Types in inventory creation are incorrect");
                }

                inventoryMap.put(typeInt, num);
                
                if (!scanner.hasNext()){
                    break;
                }
                nextLine = scanner.nextLine();
            }

        } catch (FileNotFoundException e) {
            throw new IllegalArgumentException("scanner error: " + e.getMessage());
        } catch (NoSuchElementException e){
            throw new IllegalArgumentException("Poorly written file class");
        } catch (NumberFormatException e){
            throw new IllegalArgumentException("level file includes strings where there should be numbers");
        }
    }

    /**
     *
     * @param x x value of the point
     * @param y y value of the point
     * @return the component in the cell containing the point, returns null when there is no component there
     * @exception IllegalArgumentException the position is out of bounds
     */
    public Component getComponent(float x, float y) {
        if (isOutOfBounds(x, y)){
            throw new IllegalArgumentException("Position out of bounds");
        }

        int code = Component.fakeHashCode(x, y);
        return components.get(code);
    }


    public PVector getEmptyCell(float x, float y){
        if (isOutOfBounds(x, y)){
            return null;
        }
        return new PVector((int) (x / CELL_SIZE)*CELL_SIZE, (int) (y / CELL_SIZE)*CELL_SIZE);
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
            case WALL -> new Wall(x, y, true);
            case PLANAR_MIRROR -> new PlanarMirror(x, y, true, true);
            case CURVED_MIRROR -> new CurvedMirror(x, y, true, true);
            case LASER -> new Laser(x, y, new PVector(1, 0), true, true);
            case GOAL -> new Goal(x, y, true);
            case BLOCK -> new Block(x, y, true);
            case CHECKPOINT -> new Checkpoint(x, y, true);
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
        try{
            Component previousComponent = hoveredComponent;
            hoveredComponent = getComponent(surface.pmouseX, surface.pmouseY);

            if(previousComponent != null) previousComponent.setMouseOver(false);
            if(hoveredComponent != null) hoveredComponent.setMouseOver(true);

        } catch (IllegalArgumentException exception) {
            hoveredComponent = null;
        }


        if(currentComponent != null){
            currentComponent.setSelected(true);
            if(hoveredComponent == null){
                surface.noFill();
                surface.strokeWeight(5);
                surface.stroke(112, 219, 139);
                availableCellLoc = getEmptyCell(surface.mouseX, surface.mouseY);
                if(availableCellLoc != null) surface.rect( availableCellLoc.x+ 2, availableCellLoc.y + 2, World.CELL_SIZE - 4, World.CELL_SIZE - 4);
            }
            //this is where i forgot the if statement and died
            else availableCellLoc = null;
        }

        surface.fill(75, 0, 100);
        surface.text("trash", 3 * CELL_SIZE + 30, (HEIGHT - 1) * CELL_SIZE + 20);
        Component trash = components.get(Component.fakeHashCode(3 * CELL_SIZE, (HEIGHT - 1) * CELL_SIZE));
        if(trash != null) {
            if(inventoryMap.get(trash.getTypeInt()) == null) {
                inventoryMap.put(trash.getTypeInt(), 1);
            } else {
                inventoryMap.put(trash.getTypeInt(), inventoryMap.get(trash.getTypeInt()) + 1);
            }
            components.remove(trash.fakeHashCode());
        }

        for (Component c : components.values()){
            if(!isOutOfBounds(c.getX(), c.getY())) {
                c.draw(surface);

                if (c instanceof LightSource ls) {
                    ls.turnOn();//ONLY WHILE NO BUTTON
                    for (Ray ray : ls.getRays()) {
                        Component comp = getComponent(ray.getHead().getHead().x, ray.getHead().getHead().y);
                        if (comp != null && comp.hasCollided(ray.getHead())) {
                            if(comp instanceof Goal && ((Goal)comp).getIsHit()) {
                                win = true;
                                for(Component check : components.values()) {
                                    if(check instanceof Checkpoint point) {
                                        if(!point.hasBeenHit() && point.getY() <= 8 * CELL_SIZE) {
                                            win = false;
                                        }
                                    }
                                }
                            }
                            comp.collision(ray);
                        }
                    }
                }
            }
        }

        for(int i = 0; i < 7; i++) {
            float x = (i % 4) * CELL_SIZE;
            float y = (HEIGHT - 2 + i / 4) * CELL_SIZE;
            if(components.get(Component.fakeHashCode(x, y)) == null) {
                if(inventoryMap.get(i) != null && inventoryMap.get(i) > 0) {
                    addComponent(i, x, y);
                    inventoryMap.put(i, inventoryMap.get(i) - 1);
                }
            }
            Integer count = inventoryMap.get(i);
            String dispCount;
            if(count == null || count == 0) {
                dispCount = "";
            } else if(count > 40) {
                dispCount = "∞";
            } else {
                dispCount = (count + 1) + "";
            }
            surface.textSize(20);
            surface.fill(75, 0, 100);
            surface.text(dispCount, x + 12, y + 20);
        }

        inputs(surface);
    }

    public void checkComponentClicked(int mouseX, int mouseY) {
        try {
            Component selected = currentComponent;
            currentComponent = getComponent(mouseX, mouseY);

            if(selected != null && availableCellLoc != null){
                components.remove(selected.fakeHashCode());
                selected.moveComponent(availableCellLoc);
                components.put(selected.fakeHashCode(), selected);
                selected.setSelected(false);
                resetAllLight();
            }

           //try to move it here
        } catch (IllegalArgumentException exception) {


        }

    }

    public void resetAllLight() {
        for(Component c : components.values()) {
            if (c instanceof LightSource ls) {
                ls.clearRays();
            }
            if(c instanceof Checkpoint ch) {
                ch.setHit(false);
            }
        }
    }

    public int typeInt(char c) {
        return switch(c) {
            case 'W' -> WALL;
            case 'P' -> PLANAR_MIRROR;
            case 'C' -> CURVED_MIRROR;
            case 'L' -> LASER;
            case 'G' -> GOAL;
            case 'B' -> BLOCK;
            case 'H' -> CHECKPOINT;
            default -> -1;
        };
    }

    /**
     * Deals with all keyboard input
     * @param p
     */
    public void inputs(PApplet p){
        if(p.keyPressed){
            if(currentComponent != null && p.key == PConstants.CODED){
                if(p.keyCode == PConstants.LEFT) currentComponent.rotate(-1);
                else currentComponent.rotate(1);
                resetAllLight();
            }
        }
    }
}
