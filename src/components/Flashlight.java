package components;

import core.World;
import light.Ray;
import processing.core.PApplet;
import processing.core.PConstants;
import processing.core.PVector;

public class Flashlight extends LightSource {
    /**
     * creates a default Flashlight based on the information provided
     *
     * @param x         x coordinate
     * @param y         y coordinate
     * @param direction direction the LightSource (and its emitted light) will face
     * @param mov       movable?
     * @param rot       rotatable?
     */
    public Flashlight(float x, float y, PVector direction, boolean mov, boolean rot) {
        super(x, y, direction, mov, rot);
    }

    @Override
    public boolean turnOn() {
        if(getOn()) {
            return false;
        }
        setOn(true);
        int numRays = 20;
        float angle = PConstants.PI / 8;
        for (int i = 0; i < numRays; i++) {
            float delAngle = (-angle / 2) + i * (angle / numRays);
            getRays().add(new Ray(center(), getDirection().rotate(delAngle)));
        }
        return true;
    }

    @Override
    public void draw(PApplet surface) {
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
    public int getTypeInt() {
        return World.FLASHLIGHT;
    }
}
