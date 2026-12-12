package core;

import components.*;
import components.Component;
import light.Ray;
import light.Segment;
import processing.core.PApplet;
import processing.core.PConstants;
import processing.core.PVector;
import screens.Button;
import screens.LightSwitch;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class World {

    public boolean win;
    private boolean lightOn;
    private HashMap<Integer, Component> components;
    private HashMap<Integer, Integer> inventoryMap;
    private Component currentComponent, hoveredComponent, selectedComponent;
    private PVector availableCellLoc;
    private LightSwitch lightSwitch;
    public static final int CELL_SIZE=75;
    public static final int WIDTH=8;
    public static final int HEIGHT=10;
    public static final int LASER=0, FLASHLIGHT = 1, PLANAR_MIRROR=2, CURVED_MIRROR=3, WALL=4, GOAL=5, BLOCK = 6, CHECKPOINT = 7;

    /**
     *
     * @param pathName name of the file-path
     * @throws IllegalArgumentException if the pathname doesn't work, or the file is written poorly
     */
    public World(String pathName) throws IllegalArgumentException{
        components = new HashMap<>();
        inventoryMap = new HashMap<>();

        readFile(pathName);
        lightSwitch = new LightSwitch();
    }

    /**
     *
     * @param pathName name of the file-path
     * @throws IllegalArgumentException if the pathname doesn't work, or the file is written poorly
     */
    private void readFile(String pathName) throws IllegalArgumentException{
        lightOn = false;
        try{
            Scanner scanner = new Scanner(new File(pathName));
            String nextLine = scanner.nextLine();

            //checks file start format
            if (!pathName.contains(nextLine)){
                throw new IllegalArgumentException("File must start with the filename");
            }

            //traverses to next info block
            do {
                nextLine = scanner.nextLine();
            } while (nextLine.isEmpty() || nextLine.startsWith("#"));

            //reads from grid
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

            //traverses to next info block
            while (nextLine.isEmpty() || nextLine.startsWith("#")) {
                nextLine = scanner.nextLine();
            }

            //reads placed components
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
                        components.put(pm.fakeHashCode(), pm);
                    }
                    case "C" -> {
                        float sweep = PConstants.PI;
                        CurvedMirror cm = new CurvedMirror(compX, compY, angle, sweep, false, rot);
                        components.put(cm.fakeHashCode(), cm);
                    }
                    case "F" -> {
                        Flashlight flashlight = new Flashlight(compX, compY, PVector.fromAngle(angle), false, rot);
                        components.put(flashlight.fakeHashCode(), flashlight);
                    }
                    default -> throw new IllegalArgumentException("Incorrect component character used");
                }

                nextLine = scanner.nextLine();
            }

            //traverses to next info block
            while (nextLine.isEmpty() || nextLine.startsWith("#")) {
                nextLine = scanner.nextLine();
            }

            //reads inventory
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
            throw new IllegalArgumentException("Poorly written text file");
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
            return null;
//            throw new IllegalArgumentException("Position out of bounds");
        }

        int code = Component.fakeHashCode(x, y);
        return components.get(code);
    }

    /**
     *
     * @param x x-position
     * @param y y-position
     * @return PVector pointing to the top left corner of the grid cell that contains the input point
     */
    public PVector getEmptyCell(float x, float y){
        if (isOutOfBounds(x, y)){
            return null;
        }
        return new PVector((int) (x / CELL_SIZE) * CELL_SIZE, (int) (y / CELL_SIZE) * CELL_SIZE);
    }

    /**
     *
     * @param type integer representation of the component type
     * @param x x-coordinate of the component
     * @param y y-coordinate of the component
     * @throws IllegalArgumentException the type is not defined, the position is out of bounds, or there is already
     * a component in that position
     */
    public void addFromInventory(int type, float x, float y) throws IllegalArgumentException{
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
            case FLASHLIGHT -> new Flashlight(x, y, new PVector(1, 0), true, true);
            default -> throw new IllegalArgumentException("Not a defined type!");
        };

        if (components.containsKey(c.fakeHashCode())){
            throw new IllegalArgumentException("Already a component in that grid cell");
        }

        components.put(c.fakeHashCode(), c);
    }

    /**
     *
     * @param x x-position
     * @param y y-position
     * @return true if positions are out of bounds, otherwise false
     */
    private boolean isOutOfBounds(float x, float y){

        if (y > (HEIGHT - 2) * CELL_SIZE){
            return x > 4 * CELL_SIZE;
        }
        return x < 0 || y < 0 || x > WIDTH * CELL_SIZE;
    }

    /**
     * this draws the world
     *
     * @param surface surface on which the  world is drawn
     */
    public void draw(PApplet surface){
        //highlights cells when hovered over with the mouse, or when clicked

        Component previousComponent = hoveredComponent;
        hoveredComponent = getComponent(surface.pmouseX, surface.pmouseY);

        if (previousComponent != null) previousComponent.setMouseOver(false);
        if (hoveredComponent != null) hoveredComponent.setMouseOver(true);

        if(currentComponent != null){
            currentComponent.setSelected(!currentComponent.equals(previousComponent));

//            currentComponent.setSelected(true);
            if(hoveredComponent == null){
                surface.noFill();
                surface.strokeWeight(5);
                surface.stroke(112, 219, 139);
                availableCellLoc = getEmptyCell(surface.mouseX, surface.mouseY);
                if (availableCellLoc != null) {
                    surface.rect( availableCellLoc.x+ 2, availableCellLoc.y + 2, World.CELL_SIZE - 4, World.CELL_SIZE - 4);
                }
            }
            //this is where i forgot the if statement and died
            else availableCellLoc = null;
        }

        //draws trashcan and does logic for the trashcan
        surface.fill(200);
        surface.rect(4 * CELL_SIZE,(HEIGHT - 1) * CELL_SIZE, CELL_SIZE, CELL_SIZE);
        surface.fill(75, 0, 100);
        surface.text("trash", 4 * CELL_SIZE + 30, (HEIGHT - 1) * CELL_SIZE + 20);
        Component trash = components.get(Component.fakeHashCode(4 * CELL_SIZE, (HEIGHT - 1) * CELL_SIZE));
        if(trash != null) {
            if(inventoryMap.get(trash.getTypeInt()) == null) {
                inventoryMap.put(trash.getTypeInt(), 1);
            } else {
                inventoryMap.put(trash.getTypeInt(), inventoryMap.get(trash.getTypeInt()) + 1);
            }
            components.remove(trash.fakeHashCode());
        }

        //draws and interacts with components
        for (Component c : components.values()){
            if(!isOutOfBounds(c.getX(), c.getY())) {
                c.draw(surface);
                if (c instanceof LightSource ls) {
                    if (ls.getY() < (HEIGHT - 2) * CELL_SIZE) {
                        if (lightOn) ls.turnOn();
                        else ls.turnOff();
                    }
                    rayCollision(ls);
                }
            }
        }

        displayInventory(surface);
        inputs(surface);
        lightSwitch.draw(surface);
    }

    /**
     * This collides all the rays that a light source holds with whichever
     * Component is in the grid cell that the front of the ray is in
     *
     * @param ls LightSource Component whose rays need to collide
     */
    private void rayCollision(LightSource ls){
        for (Ray ray : ls.getRays()) {
            if(ray.isDead()) {
                continue;
            }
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

    /**
     * This displays the inventory
     *
     * @param surface surface on which the inventory is drawn
     */
    private void displayInventory(PApplet surface){
        for (int i = 0; i < 8; i++) {
            float x = (i % 4) * CELL_SIZE;
            float y = (HEIGHT - 2 + (i / 4)) * CELL_SIZE;

            if(components.get(Component.fakeHashCode(x, y)) == null) {
                if(inventoryMap.get(i) != null && inventoryMap.get(i) > 0) {
                    addFromInventory(i, x, y);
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
    }

    /**
     * Takes in all mouse click input regarding the world: updates the position of a moved component, checks if the lightswitch has been licked
     *
     * @param mouseX x-position of the mouse
     * @param mouseY y-position of the mouse
     */
    public void mouseClicked(int mouseX, int mouseY) {
        //checks if the component is a valid movable component and selects/moves it if it is
        selectedComponent = currentComponent;
        currentComponent = getComponent(mouseX, mouseY);

        if(selectedComponent != null) selectedComponent.setSelected(false);
        if (selectedComponent != null && availableCellLoc != null) {
            components.remove(selectedComponent.fakeHashCode());
            selectedComponent.moveComponent(availableCellLoc);
            components.put(selectedComponent.fakeHashCode(), selectedComponent);
            selectedComponent.setSelected(false);
            resetAllLight();
        }

        //checking lightswitch input
        if(lightSwitch.contains(mouseX, mouseY)){
            lightSwitch.switchOnOff();
            lightOn = !lightOn;
        }
    }

    /**
     * resets the light in the world
     */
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

    /**
     *
     * @param c character representation of a component
     * @return integer representation of that component
     */
    public int typeInt(char c) {
        return switch(c) {
            case 'L' -> LASER;
            case 'F' -> FLASHLIGHT;
            case 'P' -> PLANAR_MIRROR;
            case 'C' -> CURVED_MIRROR;
            case 'W' -> WALL;
            case 'G' -> GOAL;
            case 'B' -> BLOCK;
            case 'H' -> CHECKPOINT;
            default -> -1;
        };
    }

    /**
     * Deals with all keyboard input
     * @param surface surface where the key is pressed
     */
    public void inputs(PApplet surface){
        if(surface.keyPressed){
            if(currentComponent != null && surface.key == PConstants.CODED){
                if(surface.keyCode == PConstants.LEFT || surface.keyCode == PConstants.DOWN) currentComponent.rotate(-1);
                else currentComponent.rotate(1);
                resetAllLight();
            }
        }
    }
}
