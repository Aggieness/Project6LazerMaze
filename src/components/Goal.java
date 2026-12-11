package components;

import core.World;
import light.Ray;
import light.Segment;
import processing.core.PApplet;

/**
 * a {@link Component} that, when hit by a {@link Ray}, allows a level to be won (if all {@link Checkpoint}s are hit)
 */
public class Goal extends Component{

    private boolean isHit;

    /**
     * creates a Goal at the given position, non-movable
     * @param x x position
     * @param y y position
     */
    public Goal(float x, float y) {
        super(x, y);
        isHit = false;
    }

    /**
     * creates a Goal at the given position
     * @param x x position
     * @param y y position
     * @param mov whether the Wall is movable
     */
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
        ray.setGrowing(false);
    }

    /**
     *
     * @return whether this Goal has been hit by a Ray
     */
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

    @Override
    public void draw(PApplet surface){
        surface.fill(105, 240, 105);
        surface.noStroke();
        surface.rect(getX(), getY(), World.CELL_SIZE, World.CELL_SIZE);
        super.draw(surface);
        surface.noFill();
    }

    @Override
    public String toString(){
        return "Goal @ [" + getX() + ", " + getY() + "]";
    }
}
