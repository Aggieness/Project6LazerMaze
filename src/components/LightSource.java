package components;

import light.CustomQueue;
import light.Ray;
import light.Segment;
import processing.core.PApplet;
import processing.core.PVector;

import java.util.ArrayList;

public abstract class LightSource extends Component{

    private ArrayList<Ray> rays;
    private PVector direction;
    private boolean on;

    public LightSource(float x, float y, PVector direction) {
        super(x, y);
        rays = new ArrayList<>();
        on = false;
        this.direction = direction;
    }

    public LightSource(float x, float y, PVector direction, boolean mov, boolean rot) {
        super(x, y, mov, rot);
        rays = new ArrayList<>();
        on = false;
        this.direction = direction;
    }

    @Override
    public void draw(PApplet surface) {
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
         direction.rotate((float) Math.toRadians(5)*dir);
    }

    /**
     * turns on the light, adding a new ray to the list
     *
     * @return true if the light was off, otherwise false
     */
    public abstract boolean turnOn();

    /**
     * turns off the light, setting the rays to dying
     *
     * @return true if the light was on, otherwise false
     */
    public abstract boolean turnOff();

    public boolean getOn(){
        return on;
    }

    public void setOn(boolean on){
        this.on = on;
    }

    public ArrayList<Ray> getRays(){
        return rays;
    }

    public void clearRays() {
        for(Ray r : rays) {
            r.reset(direction);
        }
    }

    public PVector getDirection(){
        return direction;
    }

    public boolean equals(Object o){
        if (o instanceof LightSource ls){
            return ls.fakeHashCode() == fakeHashCode();
        }
        return false;
    }


}
