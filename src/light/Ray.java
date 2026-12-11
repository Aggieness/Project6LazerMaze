package light;

import components.Component;
import core.World;
import processing.core.PApplet;
import processing.core.PVector;

public class Ray {

    private CustomQueue<Segment> segments;//rear is the head, front is the origin
    private boolean growing, dying, dead;

    public Ray(PVector pos, PVector dir) {
        growing = true;
        dying = false;
        dead = false;
        segments = new CustomQueue<>();
        segments.addRear(new Segment(pos, dir));
    }

    /**
     * updates all segments in ray
     */
    public void draw(PApplet surface){
        segments.getFront().setDying(dying);
        segments.getRear().setGrowing(growing);

        for (Segment s : segments){
            s.draw(surface);
        }

        if (segments.getFront().isDead()){
            segments.removeFront();
        }

        if(segments.isEmpty()) {
            dead = true;
        }
    }

    /**
     * adds a new segment to the Ray, allowing it to grow in a new direction
     * @param dir direction of the new segment
     */
    public void addSegment(PVector dir) {
        dir = dir.normalize();
        segments.getRear().setGrowing(false);
        segments.addRear(new Segment(segments.getRear().getHead(), dir));
    }

    public void setHead(PVector pos) {
        segments.getRear().setHead(pos.copy());
    }

    /**
     *
     * @param g true if the ray is growing
     */
    public void setGrowing(boolean g) {
        this.growing = g;
    }

    /**
     *
     * @param d true if the ray is dying
     */
    public void setDying(boolean d) {
        this.dying = d;
    }

    /**
     *
     * @return true if the ray is growing
     */
    public boolean isGrowing() {
        return growing;
    }

    public void reset(PVector pos, PVector dir) {
        segments.clear();
        segments.addRear(new Segment(pos, dir));
        growing = true;
        dying = false;
    }

    /**
     *
     * @return true if the ray is dying
     */
    public boolean isDying() {
        return dying;
    }

    public boolean isDead() {
        return dead;
    }

    public Segment getHead(){
        return segments.getRear();
    }

    public Segment getOrigin(){
        return segments.getFront();
    }

}
