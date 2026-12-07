package components;

import core.World;
import light.Ray;
import light.Segment;
import processing.core.PApplet;
import processing.core.PShape;
import java.awt.geom.Rectangle2D;

import static processing.core.PApplet.radians;

//Should also make a Rectangle2D.Double where the rectangle is to make calcuations easier

public class PlanarMirror extends Component {

    private PShape mirror;

    public PlanarMirror(float x, float y) {
        super(x, y);

    }

    public void draw(PApplet surface){
        surface.stroke(0);
        surface.strokeWeight(5);
        surface.line(getX() + 5, getY() + 5, getX() + World.CELL_SIZE - 5, getY() + World.CELL_SIZE - 5);
        super.draw(surface);
        surface.noFill();
    }

    @Override
    public boolean hasCollided(Segment seg) {
        return false;
    }

    @Override
    public void collision(Ray ray) {

    }

    @Override
    public String toString() {
        return "Planar Mirror @ [" + getX() + ", " + getY() + "]";
    }
}
