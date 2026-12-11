package components;

import core.World;
import light.Ray;
import light.Segment;
import processing.core.PApplet;
import processing.core.PShape;

public class Wall extends Component {
    PShape square;
    public Wall(float x, float y) {
        super(x, y);
    }

    public Wall(float x, float y, boolean moveable){
        super (x, y, moveable, false);
    }

    public void draw(PApplet surface){
        surface.strokeWeight(2);
        surface.fill(0, 128, 128);
        surface.stroke(0);
        surface.rect(getX(), getY(), World.CELL_SIZE, World.CELL_SIZE);
        surface.noFill();
        super.draw(surface);
    }

    @Override
    public boolean hasCollided(Segment seg) {
        return true;//This method should only be called if the segment is in the grid cell; so it should always return true
    }

    @Override
    public void collision(Ray ray) {
        ray.setGrowing(false);
    }

    @Override
    public int getTypeInt() {
        return World.WALL;
    }

    @Override
    public void rotate(int dir) {

    }

    public String toString(){
        return "Wall @ [" + getX() +", " + getY() + "]";
    }

}
