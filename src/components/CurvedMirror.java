package components;

import core.World;
import processing.core.PApplet;
import processing.core.PConstants;

public class CurvedMirror extends Mirror {

    float start;
    public CurvedMirror(float x, float y) {
        super(x, y);
        start = 0;
    }

    public void draw(PApplet surface){
        surface.stroke(0);
        surface.strokeWeight(5);
        surface.noFill();
        surface.arc(getX() + 25, getY() + 25, (float) World.CELL_SIZE - 8, (float) World.CELL_SIZE - 8, start, start + PConstants.PI);
        super.draw(surface);
    }

    public void rotate(){
        start += (PConstants.QUARTER_PI);
    }
    
}
