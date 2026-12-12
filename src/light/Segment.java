package light;

import processing.core.PApplet;
import processing.core.PVector;

public class Segment {

    private static float step = 5; // how many pixels a segment should grow
    private PVector origin, head;
    private final PVector DIRECTION;
    private boolean growing, dying;

    /**
     *
     * @param pos starting position of the segment
     * @param dir direction of travel of the segment
     */
    public Segment(PVector pos, PVector dir) {
        origin = pos.copy();
        head = pos.copy();
        growing = true;
        dying = false;
        DIRECTION = dir.copy().normalize();
    }

    /**
     *
     * @param x coordinate
     * @param y coordinate
     * @param angle the vector makes with the +x-axis in radians
     */
    public Segment(float x, float y, float angle) {
        origin = new PVector(x, y);
        head = origin.copy();
        growing = true;
        dying = false;
        DIRECTION = PVector.fromAngle(angle);
    }

    /**
     * updates the segment automatically.
     *
     * @param surface surface on which the segment is drawn
     */
    public void draw(PApplet surface) {
        if(growing) {
            step();
        }

        if(dying) {
            backStep();
        }

        if(isDead()) {
            origin = head.copy();
        }

        surface.stroke(255, 0, 0);
        surface.line(origin.x, origin.y, head.x, head.y);
    }

    /**
     * increments the end of the segment by the step amount
     */
    private void step() {
        head.add(getDir().mult(step));
    }

    /**
     * increments the start of the segment by the step amount
     */
    private void backStep() {
        origin.add(getDir().mult(step));
    }

    /**
     * sets the head of the segment to the new position
     * @param pos position to set the head to
     */
    public void setHead(PVector pos) {
        head = pos.copy();
    }

    /**
     *
     * @return A unit vector in the direction of the segment
     */
    public PVector getDir() {
        return DIRECTION.copy();
    }

    /**
     *
     * @return the vector representing the start (tail) of the segment.
     */
    public PVector getOrigin() {
        return origin.copy();
    }

    /**
     *
     * @return the vector representing the end (tip) of the segment.
     */
    public PVector getHead() {
        return head.copy();
    }

    /**
     *
     * @param g true if the segment is growing
     */
    public void setGrowing(boolean g) {
        this.growing = g;
    }

    /**
     *
     * @param d true if the segment is dying
     */
    public void setDying(boolean d) {
        this.dying = d;
    }

    /**
     *
     * @return true if the segment does not exist
     */
    public boolean isDead() {
        /*
        the logic is to compare the actual direction (start --> end) against the set direction.
        if they are in the same direction, then the dot product between the set direction and
        actual direction should be greater than zero. If they are in opposite directions (and thus
        the start has passed the end), the dot product should be less than zero. Opposite directions
        means the segment should be dead.
         */

        PVector trueDir = PVector.sub(head, origin);
        float dotProduct = PVector.dot(DIRECTION, trueDir);
        return dotProduct <= 0;
    }

    /**
     *
     * @param newStep the new step value for all segments
     */
    public static void setStep(float newStep) {
        step = newStep;
    }
}
