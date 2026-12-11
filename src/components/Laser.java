package components;

import core.World;
import light.Ray;
import processing.core.PApplet;
import processing.core.PVector;

public class Laser extends LightSource{

    public Laser(float x, float y, PVector direction) {
        super(x, y, direction);
    }

    public Laser(float x, float y, PVector direction, boolean mov, boolean rot) {
        super(x, y, direction, mov, rot);
    }


    public boolean turnOn(){
        if (getOn()){
            return false;
        }

        setOn(true);
        getRays().add(new Ray(new PVector(getX() + World.CELL_SIZE / 2f, getY() + World.CELL_SIZE / 2f), getDirection()));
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

    public void draw(PApplet surface){
//        super.draw(surface);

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

        super.draw(surface);
        surface.noFill();
    }

    @Override
    public int getTypeInt() {
        return World.LASER;
    }

    public boolean hasCollided(Ray ray){
        return false;
    }

    public String toString(){
        return "Laser @ [" + getX() + ", " + getY() + "]";
    }

}
