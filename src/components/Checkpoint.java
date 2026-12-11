package components;

import core.World;
import light.Ray;
import light.Segment;
import processing.core.PApplet;

public class Checkpoint extends Component{

    private boolean hasBeenHit;

    public Checkpoint(float x, float y){
        super(x, y);
        hasBeenHit = false;
    }

    public Checkpoint(float x, float y, boolean mov){
        super(x, y, mov, false);
        hasBeenHit = false;
    }

    @Override
    public boolean hasCollided(Segment seg) {
        return true;
    }

    @Override
    public void collision(Ray ray) {
        hasBeenHit = true;
    }

    @Override
    public int getTypeInt() {
        return World.CHECKPOINT;
    }

    public void draw(PApplet surface){
        surface.fill(255, 254, 153);
        surface.stroke(0);
        surface.rect(getX(), getY(), World.CELL_SIZE, World.CELL_SIZE);
        super.draw(surface);
        surface.noFill();
    }

    public boolean hasBeenHit() {
        return hasBeenHit;
    }

    public void setHit(boolean b) {
        hasBeenHit = b;
    }

    @Override
    public void rotate(int dir) {

    }
}
