package components;

import light.Ray;
import light.Segment;
import processing.core.PVector;

public abstract class Component {

    private PVector position;
    //TODO: make an image (I don't know how we are planning on making our image)
    private boolean movable;
    private boolean rotatable;

    public Component(float x, float y) {
        position = new PVector(x, y);
        movable = false;
        rotatable = false;
    }

    public Component(float x, float y, boolean movable, boolean rotatable){
        position = new PVector(x, y);
        this.movable = movable;
        this.rotatable = rotatable;
    }

    /**
     *
     * @param seg front segment of the ray
     * @return true if the segment has collided with the component
     */
    public boolean hasCollided(Segment seg){
        //TODO
        return false;
    }

    /**
     *
     * @param ray the ray of light that has collided with the component
     */
    public void collision(Ray ray){
        //TODO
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
}
