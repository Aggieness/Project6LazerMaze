package components;

import core.World;
import light.Ray;
import light.Segment;
import processing.core.PApplet;
import processing.core.PVector;
import java.util.ArrayList;

/**
 * a generic, abstract representation of light-emitting {@link Component}s
 */
public abstract class LightSource extends Component{

    private ArrayList<Ray> rays;
    private PVector direction;
    private boolean on;

    /**
     * creates a default LightSource based on the information provided
     * @param x x coordinate
     * @param y y coordinate
     * @param direction direction the LightSource (and its emitted light) will face
     * @param mov movable?
     * @param rot rotatable?
     */
    public LightSource(float x, float y, PVector direction, boolean mov, boolean rot) {
        super(x, y, mov, rot);
        rays = new ArrayList<>();
        on = false;
        this.direction = direction;
    }

    @Override
    public void draw(PApplet surface) {
        rays.removeIf(Ray::isDead);
        for(Ray r : rays) {
            r.draw(surface);
        }
        super.draw(surface);
    }

    @Override
    public boolean hasCollided(Segment seg) {
        return false;
    }

    @Override
    public void collision(Ray ray) {

    }

    @Override
    public void rotate(int dir) {
        if(isRotatable()) {
            direction.rotate((float) Math.toRadians(5) * dir);
        }
    }

    /**
     * turns on the light, adding a new ray to the list
     *
     * @return true if the light was off, otherwise false
     */
    public boolean turnOn() {
        if (getOn()){
            return false;
        }

        setOn(true);
        getRays().add(new Ray(new PVector(getX() + World.CELL_SIZE / 2f, getY() + World.CELL_SIZE / 2f), getDirection()));
        return true;
    }

    /**
     * turns off the light, setting the rays to dying
     *
     * @return true if the light was on, otherwise false
     */
    public boolean turnOff() {
        if (!getOn()){
            return false;
        }

        setOn(false);
        for(Ray r : rays) {
            r.setDying(true);
        }
        return true;
    }

    /**
     *
     * @return true if the LightSource is on
     */
    public boolean getOn(){
        return on;
    }

    /**
     *
     * @param on whether the LightSource will now be on or off
     */
    public void setOn(boolean on){
        this.on = on;
    }

    /**
     *
     * @return the list of {@link Ray}s
     */
    public ArrayList<Ray> getRays(){
        return rays;
    }

    /**
     * resets the light as if the LightSource were just created
     */
    public void clearRays() {
        for(Ray r : rays) {
            r.reset(center(), direction);
        }
    }

    /**
     *
     * @return the direction this LightSource faces in
     */
    public PVector getDirection(){
        return direction.copy();
    }

    @Override
    public boolean equals(Object o){
        if (o instanceof LightSource ls){
            return ls.fakeHashCode() == fakeHashCode();
        }
        return false;
    }
}
