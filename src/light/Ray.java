package light;

public class Ray {

    private CustomQueue<Segment> segments;
    private boolean growing, dying;

    public Ray() {
        segments = new CustomQueue<>();
        growing = true;
        dying = false;
    }

    /**
     * updates all segments in ray
     */
    public void tick(){
        segments.getFront().setDying(dying);

        for (Segment s : segments){
            s.tick();
        }

        if (segments.getFront().isDead()){
            segments.removeFront();
        }

        //TODO collision detection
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

    /**
     *
     * @return true if the ray is dying
     */
    public boolean isDying() {
        return dying;
    }
}
