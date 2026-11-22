package light;

import processing.core.PVector;

public class Segment {
    private static float step; // how many pixels a segment should grow by each tick; like its speed - maybe adjustable in game?
    private PVector start, end;
    private final PVector DIRECTION;
    private boolean growing, dying;

    /**
     *
     * @param pos starting position of the segment
     * @param dir direction of travel of the segment
     */
    public Segment(PVector pos, PVector dir) {
        start = pos.copy();
        end = pos.copy();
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
        start = new PVector(x, y);
        end = start.copy();
        growing = true;
        dying = false;
        DIRECTION = PVector.fromAngle(angle);
    }

    /**
     * updates the segment automatically.
     */
    public void tick() {
        if(growing) {
            step();
        }

        if(dying) {
            backStep();
        }

        // is this necessary? I suppose it makes sure that the segment won't get out of hand if
        // we leave it alive for a few ticks
        if(isDead()) {
            start = end.copy();
        }
    }

    /**
     * increments the end of the segment by the step amount
     */
    private void step() {
        end.add(getDir().mult(step));
    }

    /**
     * increments the start of the segment by the step amount
     */
    private void backStep() {
        start.add(getDir().mult(step));
    }

    /**
     *
     * @return A unit vector in the direction of the segment
     */
    private PVector getDir() {
        return DIRECTION.copy();
    }

    /**
     *
     * @return the vector representing the start (tail) of the segment.
     */
    public PVector getStart() {
        return start.copy();
    }

    /**
     *
     * @return the vector representing the end (tip) of the segment.
     */
    public PVector getEnd() {
        return end.copy();
    }

    /**
     *
     * @param g whether the segment is growing
     */
    public void setGrowing(boolean g) {
        this.growing = g;
    }

    /**
     *
     * @param d whether the segment is dying
     */
    public void setDying(boolean d) {
        this.dying = d;
    }

    /**
     *
     * @return whether the segment no longer exists.
     */
    public boolean isDead() {
        //TODO: check death detection
        /*
        the logic is to compare the actual direction (start --> end) against the set direction.
        if they are in the same direction, then the dot product between the set direction and
        actual direction should be greater than zero. If they are in opposite directions (and thus
        the start has passed the end), the dot product should be less than zero. Opposite directions
        means the segment should be dead.
         */

        PVector trueDir = PVector.sub(end, start);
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
