package components;

import core.World;
import light.Ray;
import light.Segment;
import processing.core.PApplet;

/**
 * a {@link Component} that blocks {@link Ray}s
 */
public class Wall extends Component {

    /**
     * creates a Wall at the given position, non-movable
     * @param x x position
     * @param y y position
     */
    public Wall(float x, float y) {
        super(x, y);
    }

    /**
     * creates a Wall at the given position
     * @param x x position
     * @param y y position
     * @param mov whether the Wall is movable
     */
    public Wall(float x, float y, boolean mov){
        super (x, y, mov, false);
    }

    @Override
    public void draw(PApplet surface){
        surface.strokeWeight(2);
        surface.fill(0, 128, 128);
        surface.noStroke();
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
