package components;

import core.World;
import light.Ray;
import light.Segment;
import processing.core.PApplet;
import processing.core.PConstants;
import processing.core.PVector;

/**
 * A circular arc mirror that will reflect {@link Ray}s according to the equation θ₁ = θ₂ where θ is with respect to the normal vector
 */
public class CurvedMirror extends Component{

    private static final float diameter = World.CELL_SIZE - 8;
    private static final float thickness = 5;
    private float angle;
    private float start;

    /**
     * creates a CurvedMirror given the information provided, with the default being the bottom half of a circle
     * @param x x coordinate
     * @param y y coordinate
     * @param mov movable?
     * @param rot rotatable?
     */
    public CurvedMirror(float x, float y, boolean mov, boolean rot) {
        super(x, y, mov, rot);
        start = 0;
        angle = PConstants.PI;
    }

    /**
     * creates a CurvedMirror given the information provided
     * @param x x coordinate
     * @param y y coordinate
     * @param start start angle
     * @param angle sweep angle
     * @param mov movable?
     * @param rot rotatable?
     */
    public CurvedMirror(float x, float y, float start, float angle, boolean mov, boolean rot) {
        super(x, y, mov, rot);
        this.start = (start + PConstants.TWO_PI) % PConstants.TWO_PI;
    }

    @Override
    public void draw(PApplet surface){
        surface.stroke(0);
        surface.strokeWeight(thickness);
        surface.noFill();
        surface.arc(center().x, center().y, diameter, diameter, start, start + angle);
        super.draw(surface);
    }

    @Override
    public void rotate(int dir){
        start += (float)(Math.toRadians(5) * dir);
        start = (start + angle + PConstants.TWO_PI) % PConstants.TWO_PI - angle;
    }

    @Override
    public boolean hasCollided(Segment seg) {
        PVector head = seg.getHead();
        PVector dir = pointHeading(head);
        PVector startAng = PVector.fromAngle(start);
        PVector endAng = PVector.fromAngle(start + angle);
        if(center().dist(head) >= innerR() && center().dist(head) <= outerR()) {
            if(startAng.cross(endAng).z >= 0) {
                return startAng.cross(dir).z >= 0 && dir.cross(endAng).z >= 0;
            } else {
                return startAng.cross(dir).z >= 0 || dir.cross(endAng).z >= 0;
            }
        }
        return false;
    }

    /**
     *
     * @param seg the segment with which this mirror is colliding
     * @return the point where the segment collides with this mirror
     */
    private PVector collisionPoint(Segment seg) {
        PVector head = seg.getHead();
        PVector heading = seg.getDir();
        PVector dir = pointHeading(head);
        PVector h = PVector.sub(head.copy(), center());
        float intersectionR;
        float a = dir.x * h.y + dir.y * h.y;
        if (PVector.dot(heading, dir) > 0) {
            intersectionR = innerR();
            a += (float) Math.sqrt(dir.x * dir.x * h.x * h.x + 2 * dir.x * h.x * dir.y * h.y + dir.y * dir.y * h.y * h.y - h.mag() + intersectionR * intersectionR);
        } else {
            intersectionR = outerR();
            a -= (float) Math.sqrt(dir.x * dir.x * h.x * h.x + 2 * dir.x * h.x * dir.y * h.y + dir.y * dir.y * h.y * h.y - h.mag() + intersectionR * intersectionR);
        }
        if(Float.isNaN(a)) {
            throw new IllegalArgumentException("There is no collision point!");
        }
        return PVector.sub(head, dir.mult(a));
    }

    @Override
    public void collision(Ray ray) {
        PVector collisionPoint = collisionPoint(ray.getHead());
        PVector normal = pointHeading(collisionPoint);
        PVector current = ray.getHead().getDir();
        if(PVector.dot(normal, current) > 0) {
            normal = normal.mult(-1);
        }
//        ray.setHead(collisionPoint);
        ray.addSegment(PVector.fromAngle(2 * normal.heading() - current.heading() + PConstants.PI));
    }

    @Override
    public int getTypeInt() {
        return World.CURVED_MIRROR;
    }

    @Override
    public String toString(){
        return "Curved Mirror @ [" + getX() + ", " + getY() + "]";
    }

    /**
     *
     * @param point a point in the world
     * @return a normalized vector representing the angle the point makes with the mirror's center
     */
    private PVector pointHeading(PVector point) {
        return PVector.sub(point, center()).normalize();
    }

    /**
     *
     * @return the radius of the circle containing the outer edge of the mirror
     */
    private float outerR() {
        return (diameter + thickness) / 2;
    }

    /**
     *
     * @return the radius of the circle containing the inner edge of the mirror
     */
    private float innerR() {
        return (diameter - thickness) / 2;
    }
}
