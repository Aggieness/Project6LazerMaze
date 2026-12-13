package components;

import core.World;
import light.Ray;
import processing.core.PApplet;
import processing.core.PConstants;
import processing.core.PVector;

/**
 * A {@link LightSource} that emits one {@link Ray} straight forward
 */
public class Laser extends LightSource{

    /**
     * creates a Laser given the information provided
     * @param x x position
     * @param y y position
     * @param direction direction the laser and its emitted light faces in
     * @param mov movable?
     * @param rot rotatable?
     */
    public Laser(float x, float y, PVector direction, boolean mov, boolean rot) {
        super(x, y, direction, mov, rot);
    }

    @Override
    public void draw(PApplet surface){
        super.draw(surface);

        surface.fill(237, 225, 180);
        surface.stroke(0);
        surface.strokeWeight(4);

        float x = getX() + World.CELL_SIZE / 10f;
        float y = getY() + World.CELL_SIZE / 3f;
        float width = World.CELL_SIZE * 4 / 5f;
        float height = World.CELL_SIZE / 3f;

        surface.pushMatrix();
        surface.translate(x + width / 2f, y + height / 2f);
        surface.rotate(getDirection().heading());
        surface.rect(-width / 2f, -height / 2f, width, height);
        surface.fill(204, 18, 18);
        surface.rect(width * 3 / 10f, -height / 2f, width / 5f, height);
        surface.popMatrix();

        surface.noFill();
    }

    @Override
    public void turnOn() {
        if (getOn()){
            return;
        }

        setOn(true);
        getRays().add(new Ray(new PVector(getX() + World.CELL_SIZE / 2f, getY() + World.CELL_SIZE / 2f), getDirection()));
    }

    @Override
    public int getTypeInt() {
        return World.LASER;
    }

    @Override
    public String toString(){
        return "Laser @ [" + getX() + ", " + getY() + "]";
    }
}
