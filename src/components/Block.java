package components;

import core.World;
import light.Ray;
import light.Segment;
import processing.core.PApplet;

/**
 * a {@link Component} that allows {@link Ray}s to pass through, but prevents other {@link Component}s from being placed there
 */
public class Block extends Component{

    /**
     * creates a Block at the given position, non-movable
     * @param x x position
     * @param y y position
     */
    public Block(float x, float y){
        super(x, y);
    }

    /**
     * creates a Block at the given position
     * @param x x position
     * @param y y position
     * @param mov whether the Wall is movable
     */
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

    @Override
    public void draw(PApplet surface){
        surface.fill(166, 166, 166, 150);
        surface.noStroke();
        surface.rect(getX(), getY(), World.CELL_SIZE, World.CELL_SIZE);
        super.draw(surface);

        super.draw(surface);
    }
}
