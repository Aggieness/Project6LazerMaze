package components;

import core.World;
import light.Ray;
import light.Segment;
import processing.core.PApplet;
import processing.core.PConstants;
import processing.core.PVector;

public class CurvedMirror extends Component{

    private static final float diameter = World.CELL_SIZE - 8;
    private static final float thickness = 5;
    private float angle;
    private float start;

    public CurvedMirror(float x, float y) {
        super(x, y);
        start = 0;
        angle = PConstants.PI;
    }

    public CurvedMirror(float x, float y, float start, float angle) {
        super(x, y);
        this.angle = angle;
        this.start = start;

    }

    public void draw(PApplet surface){
        surface.stroke(0);
        surface.strokeWeight(thickness);
        surface.noFill();
        surface.arc(center().x, center().y, diameter, diameter, start, start + angle);
        super.draw(surface);
    }

    public void rotate(){
        start += (PConstants.QUARTER_PI);
    }

    @Override
    public boolean hasCollided(Segment seg) {
        return collisionPoint(seg) != null;
    }

    private PVector collisionPoint(Segment seg) {
        PVector head = seg.getHead();
        PVector heading = seg.getDir();
        PVector dir = pointHeading(head);
        if(dir.heading() >= start && dir.heading() <= start + angle) {
            if(center().dist(head) >= innerR() && center().dist(head) <= outerR()) {
                PVector h = PVector.sub(head.copy(), center());
                float intersectionR;
                float a = dir.x * h.y + dir.y * h.y;
                if(PVector.dot(heading, dir) > 0) {
                    intersectionR = innerR();
                    a += (float) Math.sqrt(dir.x * dir.x * h.x * h.x + 2 * dir.x * h.x * dir.y * h.y + dir.y * dir.y * h.y * h.y - h.mag() + intersectionR * intersectionR);
                } else {
                    intersectionR = outerR();
                    a -= (float) Math.sqrt(dir.x * dir.x * h.x * h.x + 2 * dir.x * h.x * dir.y * h.y + dir.y * dir.y * h.y * h.y - h.mag() + intersectionR * intersectionR);
                }
                return PVector.sub(head, dir.mult(a));
            }
        }
        return null;
    }

    @Override
    public void collision(Ray ray) {//STILL HAVE TO RESET SEGMENT END POSITION
        PVector collisionPoint = collisionPoint(ray.getHead());
        PVector normal = pointHeading(collisionPoint).normalize();
        PVector current = ray.getHead().getHead().normalize();
        if(PVector.dot(normal, current) > 0) {
            normal = normal.mult(-1);
        }
        ray.setHead(collisionPoint);
        ray.addSegment(normal.rotate(normal.heading() - current.mult(-1).heading()));
    }

    public String toString(){
        return "Curved Mirror @ [" + getX() + ", " + getY() + "]";
    }

    private PVector pointHeading(PVector point) {
        return PVector.sub(point, center()).normalize();
    }

    private float outerR() {
        return (diameter + thickness) / 2;
    }

    private float innerR() {
        return (diameter - thickness) / 2;
    }
}
