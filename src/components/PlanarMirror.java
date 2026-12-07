package components;

import core.World;
import light.Ray;
import light.Segment;
import processing.core.PApplet;
import processing.core.PConstants;
import processing.core.PShape;
import processing.core.PVector;

import java.awt.geom.Rectangle2D;

import static processing.core.PApplet.radians;

//Should also make a Rectangle2D.Double where the rectangle is to make calcuations easier

public class PlanarMirror extends Component {

    public static final float thickness = 5;
    public static final float length = World.CELL_SIZE - 5;
    private PShape mirror;
    private float angle;

    public PlanarMirror(float x, float y) {
        super(x, y);
        angle = -PConstants.PI / 2;
    }

    public PlanarMirror(float x, float y, float angle) {
        super(x, y);
        this.angle = angle;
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
        return collisionPoint(seg) != null;
    }

    @Override
    public void collision(Ray ray) {

    }

    private PVector collisionPoint(Segment seg) {
        return null;
    }

    private PVector startPoint() {
        return PVector.sub(center(), PVector.fromAngle(angle).mult(length / 2));
    }

    private PVector endPoint() {
        return PVector.add(center(), PVector.fromAngle(angle).mult(length / 2));
    }

    @Override
    public String toString() {
        return "Planar Mirror @ [" + getX() + ", " + getY() + "]";
    }
}
