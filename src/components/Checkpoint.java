package components;

import core.World;
import light.Ray;
import light.Segment;
import processing.core.PApplet;

/**
 * a {@link Component} that must be hit by a {@link Ray} before a level can be won
 */
public class Checkpoint extends Component{

    private boolean hasBeenHit;

    /**
     * creates a CheckPoint at the given position, non-movable
     * @param x x position
     * @param y y position
     */
    public Checkpoint(float x, float y){
        super(x, y);
        hasBeenHit = false;
    }

    /**
     * creates a CheckPoint at the given position
     * @param x x position
     * @param y y position
     * @param mov whether the Wall is movable
     */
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

    @Override
    public void draw(PApplet surface){
        surface.fill(255, 254, 153, 150);
        surface.noStroke();
        surface.rect(getX(), getY(), World.CELL_SIZE, World.CELL_SIZE);
        super.draw(surface);
        surface.noFill();
    }

    /**
     *
     * @return whether this CheckPoint has been hit by a Ray
     */
    public boolean hasBeenHit() {
        return hasBeenHit;
    }

    /**
     * this
     * @param b whether this CheckPoint has been hit by a Ray
     */
    public void setHit(boolean b) {
        hasBeenHit = b;
    }

    @Override
    public void rotate(int dir) {

    }
}
