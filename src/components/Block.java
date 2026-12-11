package components;

import core.World;
import light.Ray;
import light.Segment;
import processing.core.PApplet;

public class Block extends Component{

    public Block(float x, float y){
        super(x, y);
    }

    public Block(float x, float y, boolean mov){
        super(x, y, mov, false);
    }

    @Override
    public boolean hasCollided(Segment seg) {
        return true;
    }

    @Override
    public void collision(Ray ray) {

    }

    @Override
    public int getTypeInt() {
        return World.BLOCK;
    }

    @Override
    public void rotate(int dir) {

    }

    public void draw(PApplet surface){
        surface.fill(166, 166, 166);
        surface.stroke(0);
        surface.rect(getX(), getY(), World.CELL_SIZE, World.CELL_SIZE);
        super.draw(surface);

        super.draw(surface);
    }

}
