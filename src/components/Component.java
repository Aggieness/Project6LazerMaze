package components;

import core.World;
import light.Ray;
import light.Segment;
import processing.core.PApplet;
import processing.core.PVector;

/**
 * A generic, abstract version of the interactable objects in {@link World}
 */
public abstract class Component{

    private PVector position;
    private boolean movable, selected, mouseOver;
    private boolean rotatable;

    /**
     * Creates a default version of the component at x, y
     * @param x x position
     * @param y y position
     */
    public Component(float x, float y) {
        position = new PVector(x, y);
        movable = false;
        rotatable = false;
    }

    /**
     * Customizable constructor
     * @param x x position
     * @param y y position
     * @param mov whether the Component is moveable
     * @param rot whether the Component is rotatable
     */
    public Component(float x, float y, boolean mov, boolean rot) {
        position = new PVector(x, y);
        movable = mov;
        rotatable = rot;
    }

    /**
     * draws the Component on the surface
     * @param surface PApplet the "surface" we draw on
     */
    public void draw(PApplet surface){
        if (selected || (mouseOver && (movable || rotatable))){
            surface.push();
            surface.noFill();
            surface.strokeWeight(5);
            surface.stroke(selected ? surface.color(112, 219, 139) : surface.color(144, 213, 255));
            surface.rect(getX() + 2, getY() + 2, World.CELL_SIZE - 4, World.CELL_SIZE - 4);
            surface.pop();
        }


    }

    /**
     *
     * @return the coordinates at the center of the grid cell containing the Component
     */
    public PVector center() {
        return new PVector(getX() + World.CELL_SIZE / 2f, getY() + World.CELL_SIZE / 2f);
    }

    /**
     *
     * @param seg front segment of the ray
     * @return true if the segment has collided with the component
     */
    public abstract boolean hasCollided(Segment seg);

    /**
     * performs the necessary calculations to tell a Ray what to do when colliding with this Component
     * @param ray the ray of light that has collided with the component
     */
    public abstract void collision(Ray ray);

    /**
     *
     * @return Whether the component should be allowed to be moved by the player
     */
    public boolean isMovable() {
        return movable;
    }

    /**
     *
     * @return Whether the component should be allowed to be rotated by the player
     */
    public boolean isRotatable() {
        return rotatable;
    }

    /**
     *
     * @return The x coordinate of the component
     */
    public float getX(){
        return position.x;
    }

    /**
     *
     * @return The y coordinate of the component
     */
    public float getY(){
        return position.y;
    }

    /**
     *
     * @return this Component type's integer representation in World
     */
    public abstract int getTypeInt();

    /**
     *
     * @return positional fakeHashCode of this Component
     */
    public int fakeHashCode() {
        return fakeHashCode(getX(), getY());
    }

    /**
     *
     * @param x x position
     * @param y y position
     * @return our semi-hash representation of a position in the World
     */
    public static int fakeHashCode(float x, float y) {
        int xN = (int)(x / World.CELL_SIZE);
        int yN = (int)(y / World.CELL_SIZE);
        return World.WIDTH * yN + xN;
    }

    /**
     *
     * @param newLoc the location this Component will move to
     */
    public void moveComponent(PVector newLoc){
        if(movable){
            position = newLoc;
        }
    }

    /**
     * Rotates the component by 5 degrees
     * @param dir The direction of rotation, -1 being to the left, and 1 being to the right
     */
    public abstract void rotate(int dir);

    /**
     *
     * @param b whether the mouse is over this Component
     */
    public void setMouseOver(boolean b){
        mouseOver = b;
    }

    /**
     *
     * @param b whether this Component will be movable
     */
    public void setMovable(boolean b){
        movable = b;
    }

    /**
     *
     * @param b whether this Component will be rotatable
     */
    public void setRotatable(boolean b) {
        rotatable = b;
    }

    /**
     *
     * @param b whether this Component is currently selected by a player
     */
    public void setSelected(boolean b){
        if(movable) selected = b;
    }
}
