package components;

import core.World;
import light.Ray;
import light.Segment;
import processing.core.PApplet;

public class Goal extends Component{

    private boolean isHit;

    public Goal(float x, float y) {
        super(x, y);
        isHit = false;
    }

    public Goal(float x, float y, boolean mov) {
        super(x, y, mov, false);
        isHit = false;
    }

    @Override
    public boolean hasCollided(Segment segment){
        return true;//same logic as wall
    }

    @Override
    public void collision(Ray ray) {
        isHit = true;
    }

    public boolean getIsHit(){
        return isHit;
    }

    @Override
    public int getTypeInt() {
        return World.GOAL;
    }

    @Override
    public void rotate(int dir) {

    }

    public void draw(PApplet surface){
        surface.fill(105, 240, 105);
        surface.stroke(0);
        surface.rect(getX(), getY(), World.CELL_SIZE, World.CELL_SIZE);
        super.draw(surface);
        surface.noFill();
    }

    public String toString(){
        return "Goal @ [" + getX() + ", " + getY() + "]";
    }
}
