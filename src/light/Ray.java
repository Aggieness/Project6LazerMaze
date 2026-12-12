package light;

import processing.core.PApplet;
import processing.core.PVector;

public class Ray {

    private CustomQueue<Segment> segments;//rear is the head, front is the origin
    private boolean growing, dying, dead;

    /**
     * makes a new ray at position pos facing the directing dir
     *
     * @param pos start position of the ray
     * @param dir direction that the ray is pointing
     */
    public Ray(PVector pos, PVector dir) {
        growing = true;
        dying = false;
        dead = false;
        segments = new CustomQueue<>();
        segments.addRear(new Segment(pos, dir));
    }

    /**
     * updates all segments in ray
     *
     * @param surface surface on which the rays are drawn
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
     *
     * @param dir direction of the new segment
     */
    public void addSegment(PVector dir) {
        dir = dir.normalize();
        segments.getRear().setGrowing(false);
        segments.addRear(new Segment(segments.getRear().getHead(), dir));
    }

    /**
     *
     * @param g true if the ray is growing, otherwise false
     */
    public void setGrowing(boolean g) {
        this.growing = g;
    }

    /**
     *
     * @param d true if the ray is dying, otherwise false
     */
    public void setDying(boolean d) {
        this.dying = d;
    }

    /**
     * returns true if the ray is growing, otherwise returns false
     *
     * @return true if the ray is growing, otherwise false
     */
    public boolean isGrowing() {
        return growing;
    }

    /**
     * resets the ray to the give position and direction
     *
     * @param pos position the ray is in
     * @param dir direction the ray is in
     */
    public void reset(PVector pos, PVector dir) {
        segments.clear();
        segments.addRear(new Segment(pos, dir));
        growing = true;
        dying = false;
    }

    /**
     *
     * @return true if the ray is dying, otherwise false
     */
    public boolean isDying() {
        return dying;
    }

    /**
     *
     * @return true if the ray is dead, otherwise false
     */
    public boolean isDead() {
        return dead;
    }

    /**
     *
     * @return the segment at the head of the ray
     */
    public Segment getHead(){
        return segments.getRear();
    }

    /**
     *
     * @return segment at the origin of the ray
     */
    public Segment getOrigin(){
        return segments.getFront();
    }

}
