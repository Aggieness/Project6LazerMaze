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
        setOn(true);
        int numRays = 20;
        float angle = PConstants.PI / 10;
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

        float x = center().x;
        float y = center().y;
        float width = World.CELL_SIZE * 4 / 5f;
        float height = World.CELL_SIZE / 3f;

        surface.pushMatrix();
        surface.translate(x, y);
        surface.rotate(getDirection().heading());

        surface.fill(100, 100, 100);
        surface.rect(-width / 2, -height / 2, width - 10, height);
//        surface.quad(-width / 1.5f, );

        surface.popMatrix();

        surface.noFill();
    }

    @Override
    public int getTypeInt() {
        return World.FLASHLIGHT;
    }
}
