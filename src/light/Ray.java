package light;

import components.Component;
import core.World;
import processing.core.PVector;

public class Ray {

    private CustomQueue<Segment> segments;//rear is the head, front is the origin
    private World world;
    private boolean growing, dying;

    public Ray(PVector pos, PVector dir, World inWorld) {
        growing = true;
        dying = false;
        world = inWorld;
        segments = new CustomQueue<>();
        segments.addRear(new Segment(pos, dir));
    }

    /**
     * updates all segments in ray
     */
    public void tick(){
        segments.getFront().setDying(dying);
        segments.getRear().setGrowing(growing);

        for (Segment s : segments){
            s.tick();
        }

        if (segments.getFront().isDead()){
            segments.removeFront();
        }

        PVector head = segments.getRear().getHead();
        Component currentComponent = world.getComponent(head.x, head.y);
        if(currentComponent != null && currentComponent.hasCollided(this.segments.getRear())) {//if the ray is in a grid square with a component and colliding with it
            currentComponent.collision(this);
        }
    }

    /**
     * adds a new segment to the Ray, allowing it to grow in a new direction
     * @param dir direction of the new segment
     */
    public void addSegment(PVector dir) {
        dir = dir.normalize();
        segments.getFront().setGrowing(false);
        segments.addRear(new Segment(segments.getRear().getHead(), dir));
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
