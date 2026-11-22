package light;

import processing.core.PVector;

public class Segment {
    private static float step; // how many pixels a segment should grow by each tick; like its speed - maybe adjustable in game?
    private PVector start, end;
    private boolean growing, dying;

    public Segment(PVector pos) {
        start = pos.copy();
        end = pos.copy();
        growing = true;
        dying = false;
    }
    public Segment(float x, float y) {
        start = new PVector(x, y);
        end = start.copy();
        growing = true;
        dying = false;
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
        return PVector.sub(end, start).normalize();
    }

    /**
     *
     * @return the vector representing the start of the segment.
     */
    public PVector getStart() {
        return start.copy();
    }

    /**
     *
     * @return the vector representing the end of the segment.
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
    public boolean isDead() {//TODO: death detection
        return false;
    }

    /**
     *
     * @param newStep the new step value for segments
     */
    public static void setStep(float newStep) {
        step = newStep;
    }
}
