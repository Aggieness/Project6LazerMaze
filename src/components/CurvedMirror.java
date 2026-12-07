package components;

import core.World;
import light.Ray;
import light.Segment;
import processing.core.PApplet;
import processing.core.PConstants;
import processing.core.PVector;

public class CurvedMirror extends Component{

    private static final float diameter = World.CELL_SIZE - 8f;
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
        PVector point = seg.getHead();
        PVector heading = seg.getDir();
        if(pointHeading(point).heading() >= start && pointHeading(point).heading() <= start + angle) {
            if(center().dist(point) >= innerR() && center().dist(point) <= outerR()) {
                //TODO: calculate the point where they do intersect
            }
        }
        return null;
    }

    private PVector pointHeading(PVector point) {
        return PVector.sub(point, center()).normalize();
    }

    private PVector center() {
        return new PVector(getX() + World.CELL_SIZE / 2f, getY() + World.CELL_SIZE / 2f);
    }

    private float outerR() {
        return (diameter + thickness) / 2;
    }

    private float innerR() {
        return (diameter - thickness) / 2;
    }

    @Override
    public void collision(Ray ray) {

    }

    public String toString(){
        return "Curved Mirror @ [" + getX() + ", " + getY() + "]";
    }
    
}
