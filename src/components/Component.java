package components;

import core.World;
import light.Ray;
import light.Segment;
import processing.core.PApplet;
import processing.core.PShape;
import processing.core.PVector;

//Each component is either a PShape or a Shape
public abstract class Component extends PShape{

    private PVector position;
    private boolean movable;
    private boolean rotatable;
    private PShape shape; //must be a SVG file, use Adobe Illustrator (provided by Bowdoin) to make graphics

    public Component(float x, float y, String imageName) {
        position = new PVector(x, y);
        movable = false;
        rotatable = false;
        //shape = loadShape(imageName);
    }

    public Component(float x, float y) {
        position = new PVector(x, y);
        movable = false;
        rotatable = false;
        shape = null;
    }

    /**
     *
     * @param seg front segment of the ray
     * @return true if the segment has collided with the component
     */
    public abstract boolean hasCollided(Segment seg);

    /**
     *
     * @param ray the ray of light that has collided with the component
     */
    public abstract void collision(Ray ray);

    public void draw(PApplet surface){
        //this is the default for all components
    }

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


    public int fakeHashCode() {
        return (int) ((World.WIDTH * getY() + getX()) / World.CELL_SIZE);
    }
}
