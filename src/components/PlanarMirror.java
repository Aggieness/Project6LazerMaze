package components;

import core.World;
import light.Ray;
import light.Segment;
import processing.core.PApplet;
import processing.core.PConstants;
import processing.core.PShape;
import processing.core.PVector;

//Should also make a Rectangle2D.Double where the rectangle is to make calcuations easier

public class PlanarMirror extends Component {

    public static final float thickness = 5;
    public static final float length = World.CELL_SIZE - 5;
    private PVector normal;

    public PlanarMirror(float x, float y) {
        super(x, y);
        normal = PVector.fromAngle(PConstants.PI / 2);
    }

    public PlanarMirror(float x, float y, float angle) {
        super(x, y);
        this.normal = PVector.fromAngle(angle);
    }

    public void draw(PApplet surface){
        surface.stroke(0);
        surface.strokeWeight(thickness);
        surface.line(startPoint().x, startPoint().y, endPoint().x, endPoint().y);
        super.draw(surface);
        surface.noFill();
    }

    @Override
    public boolean hasCollided(Segment seg) {
        PVector normal = this.normal.copy();
        PVector head = seg.getHead().copy();
        PVector relativePos = PVector.sub(head, center()).rotate(normal.heading() - PConstants.PI / 2);
        if(relativePos.x >= -length / 2 && relativePos.x <= length / 2) {
            return relativePos.y >= -thickness / 2 && relativePos.y <= thickness / 2;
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

//        ray.setHead(collisionPoint(ray.getHead()));
        ray.addSegment(PVector.fromAngle(2 * normal.heading() - current.heading() + PConstants.PI));
    }

    @Override
    public int getTypeInt() {
        return 1;
    }

    @Override
    public void rotate(int dir) {
        normal.rotate((float) Math.toRadians(5)*dir);
    }

    private PVector collisionPoint(Segment seg) {
        PVector normal = this.normal.copy();
        PVector origin = seg.getOrigin().copy();
        PVector head = seg.getHead().copy();
        PVector dir = seg.getDir().copy();
        PVector relativePos = PVector.sub(head, center()).rotate(normal.heading() - PConstants.PI / 2);
        PVector newStart;
        PVector newEnd;
        if(PVector.dot(dir, normal) > 0) {
            newStart = PVector.sub(startPoint(), normal.mult(thickness / 2));
            newEnd = PVector.sub(endPoint(), normal.mult(thickness / 2));
        } else {
            newStart = PVector.add(startPoint(), normal.mult(thickness / 2));
            newEnd = PVector.add(endPoint(), normal.mult(thickness / 2));
        }
        float denom = (newStart.x - newEnd.x)*(origin.y - head.y) - (newStart.y - newEnd.y)*(origin.x - head.x);
        if(denom == 0) {
            throw new IllegalArgumentException("There is no collision point!");
        }
        float num1 = (newStart.x * newEnd.y - newStart.y * newEnd.x);
        float num2 = (origin.x * head.y - origin.y * head.x);
        float finalX = (num1 * (origin.x - head.x) - num2 * (newStart.x - newEnd.x))/ denom;
        float finalY = (num1 * (origin.y - head.y) - num2 * (newStart.y - newEnd.y)) / denom;
        return new PVector(finalX, finalY);//Line intersection formula: https://en.wikipedia.org/wiki/Line%E2%80%93line_intersection
    }

    private PVector startPoint() {
        return PVector.add(center(), normal.copy().rotate(-PConstants.HALF_PI).mult(length / 2));
    }

    private PVector endPoint() {
        return PVector.add(center(), normal.copy().rotate(PConstants.HALF_PI).mult(length / 2));
    }

    @Override
    public String toString() {
        return "Planar Mirror @ [" + getX() + ", " + getY() + "]";
    }
}
