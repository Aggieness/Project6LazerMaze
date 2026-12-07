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
    }

    public CurvedMirror(float x, float y, float angle) {
        super(x, y);
        this.angle = angle;
        start = 0;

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
        PVector origin = seg.getOrigin();
        PVector heading = seg.getDir();
        PVector dir = pointHeading(head);
        if(dir.heading() >= start && dir.heading() <= start + angle) {
            if(center().dist(head) >= innerR() && center().dist(head) <= outerR()) {
                float intersectionR;
                if(PVector.dot(heading, dir) > 0) {
                    intersectionR = innerR();
                } else {
                    intersectionR = outerR();
                }

                return dir.mult((outerR() + innerR()) / 2f).add(center());//ignoring thickness (reflects off of the middle of the mirror)
            }
        }
        return null;
    }

    @Override
    public void collision(Ray ray) {//STILL HAVE TO RESET SEGMENT END POSITION
        PVector normal = pointHeading(collisionPoint(ray.getHead())).normalize();
        PVector current = ray.getHead().getHead().normalize();
        if(PVector.dot(normal, current) > 0) {
            normal = normal.mult(-1);
        }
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
