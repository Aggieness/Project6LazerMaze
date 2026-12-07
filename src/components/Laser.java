package components;

import light.Ray;
import processing.core.PApplet;
import processing.core.PVector;

public class Laser extends LightSource{

    public Laser(float x, float y, PVector direction) {
        super(x, y, direction);
    }


    public boolean turnOn(){
        if (getOn()){
            return false;
        }

        setOn(true);
        getRays().add(new Ray(new PVector(getX(), getY()), getDirection()));
        return true;
    }

    public boolean turnOff(){
        if (!getOn()){
            return false;
        }

        setOn(false);
        getRays().getLast().setDying(false);
        return true;
    }

    public String toString(){
        return "Laser @ [" + getX() + ", " + getY() + "]";
    }

}
