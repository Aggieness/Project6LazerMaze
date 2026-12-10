package components;

import core.World;
import light.Ray;
import light.Segment;
import processing.core.PApplet;

public class Goal extends Component{

    public Goal(float x, float y) {
        super(x, y);
    }

    @Override
    public boolean hasCollided(Segment seg) {
        return true;//same logic as wall
    }

    @Override
    public void collision(Ray ray) {

    }

    @Override
    public int getTypeInt() {
        return 4;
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
