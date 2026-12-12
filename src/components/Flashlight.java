package components;

import core.World;
import light.Ray;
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
    public int getTypeInt() {
        return World.FLASHLIGHT;
    }
}
