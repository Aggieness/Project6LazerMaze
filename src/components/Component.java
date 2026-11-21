package components;

import processing.core.PVector;

public abstract class Component {

    private PVector position;
    //TODO: make an image
    private boolean movable;
    private boolean rotatable;

    public Component(float x, float y) {
        position = new PVector(x, y);
        movable = false;
        rotatable = false;
    }


}
