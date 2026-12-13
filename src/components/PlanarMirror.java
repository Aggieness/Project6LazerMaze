package components;

import core.World;
import light.Ray;
import light.Segment;
import processing.core.PApplet;
import processing.core.PConstants;
import processing.core.PVector;

/**
 * A flat mirror that will reflect {@link Ray}s according to the equation θ₁ = θ₂ where θ is with respect to the normal vector
 */
public class PlanarMirror extends Component {

    public static final float WIDTH = 5;
    public static final float LENGTH = World.CELL_SIZE - 5;
    private PVector normal;

    /**
     * creates a PlanarMirror given the information provided
     * @param x x position
     * @param y y position
     * @param mov movable?
     * @param rot rotatable?
     */
    public PlanarMirror(float x, float y, boolean mov, boolean rot) {
        super(x, y, mov, rot);
        normal = PVector.fromAngle(PConstants.QUARTER_PI);
    }

    /**
     * creates a PlanarMirror given the information provided
     * @param x x position
     * @param y y position
     * @param angle angle of the normal vector
     * @param mov movable?
     * @param rot rotatable?
     */
    public PlanarMirror(float x, float y, float angle, boolean mov, boolean rot) {
        super(x, y, mov, rot);
        this.normal = PVector.fromAngle(angle);
    }

    @Override
    public void draw(PApplet surface){
        surface.stroke(0);
        surface.strokeWeight(WIDTH);
        surface.line(startPoint().x, startPoint().y, endPoint().x, endPoint().y);
        super.draw(surface);
        surface.noFill();
    }

    @Override
    public boolean hasCollided(Segment seg) {
        PVector normal = this.normal.copy();
        PVector head = seg.getHead();
        PVector relativePos = PVector.sub(head, center()).rotate(-normal.heading() - PConstants.PI / 2);
        if(relativePos.x >= - LENGTH / 2 && relativePos.x <= LENGTH / 2) {
            return relativePos.y >= -WIDTH / 2 && relativePos.y <= WIDTH / 2;
        }
        return false;
    }

    @Override
    public void collision(Ray ray) {
        PVector current = ray.getHead().getDir().copy();
        PVector normal = this.normal.copy();
        if(PVector.dot(normal, current) > 0) {
            normal = normal.mult(-1);
        }
        ray.addSegment(PVector.fromAngle(2 * normal.heading() - current.heading() + PConstants.PI));
    }

    @Override
    public int getTypeInt() {
        return World.PLANAR_MIRROR;
    }

    @Override
    public void rotate(int dir) {
        if(isRotatable()) {
            normal.rotate((float) Math.toRadians(5) * dir);
        }
    }

    /**
     *
     * @return the PVector representation of the edge of the mirror to the left of the normal vector
     */
    private PVector startPoint() {
        return PVector.add(center(), normal.copy().rotate(-PConstants.HALF_PI).mult(LENGTH / 2));
    }

    /**
     *
     * @return the PVector representation of the edge of the mirror to the right of the normal vector
     */
    private PVector endPoint() {
        return PVector.add(center(), normal.copy().rotate(PConstants.HALF_PI).mult(LENGTH / 2));
    }

    @Override
    public String toString() {
        return "Planar Mirror @ [" + getX() + ", " + getY() + "]";
    }
}
