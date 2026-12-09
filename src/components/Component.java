package components;
import core.World;
import light.Ray;
import light.Segment;
import processing.core.PApplet;
import processing.core.PImage;
import processing.core.PShape;
import processing.core.PVector;

public abstract class Component{

    private PVector position;
    private boolean movable;
    private boolean rotatable;
    private PImage image;
    private boolean selected;

    public Component(float x, float y, PImage imageName) {
        position = new PVector(x, y);
        movable = false;
        rotatable = false;
        image = imageName;
    }

    public Component(float x, float y) {
        position = new PVector(x, y);
        movable = false;
        rotatable = false;
        image = null;
    }


    public void draw(PApplet surface){
        if(image != null){
            surface.image(image, position.x, position.y);
        }

        if(selected){

        }
    }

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
     *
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


    public int fakeHashCode() {
        return fakeHashCode(getX(), getY());
    }

    public static int fakeHashCode(float x, float y) {
        int xN = (int)(x / World.CELL_SIZE);
        int yN = (int)(y / World.CELL_SIZE);
        return World.WIDTH * xN + yN;
    }
}
