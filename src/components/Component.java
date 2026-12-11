package components;
import core.World;
import light.Ray;
import light.Segment;
import processing.core.PApplet;
import processing.core.PImage;
import processing.core.PVector;

public abstract class Component{

    private PVector position;
    private boolean movable, selected, mouseOver;
    private boolean rotatable;
    private PImage image;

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

    public Component(float x, float y, boolean mov, boolean rot) {
        position = new PVector(x, y);
        movable = mov;
        rotatable = rot;
        image = null;
    }

    /**
     *
     * @param surface PApplet the "surface" we draw on
     */
    public void draw(PApplet surface){
        if(image != null){
            surface.image(image, position.x, position.y);
        }

        if (selected || (mouseOver && (movable || rotatable))){
            surface.push();
            surface.noFill();
            surface.strokeWeight(5);
            surface.stroke(selected ? surface.color(112, 219, 139) : surface.color(144, 213, 255));
            surface.rect(getX() + 2, getY() + 2, World.CELL_SIZE - 4, World.CELL_SIZE - 4);
            surface.pop();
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

    public abstract int getTypeInt();

    public int fakeHashCode() {
        return fakeHashCode(getX(), getY());
    }

    public static int fakeHashCode(float x, float y) {
        int xN = (int)(x / World.CELL_SIZE);
        int yN = (int)(y / World.CELL_SIZE);
        return World.WIDTH * yN + xN;
    }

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

    //maybe a better way to optimize this?
    public void setMouseOver(boolean b){
        mouseOver = b;
    }

    public void setMovable(boolean b){
        movable = b;
    }

    public void setRotatable(boolean b) {
        rotatable = b;
    }

    public void setSelected(boolean b){
        selected = b;
    }
}
