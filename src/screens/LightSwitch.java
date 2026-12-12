package screens;

import core.World;
import processing.core.PApplet;

public class LightSwitch extends Button{

    private boolean isOn;

    /**
     * makes a lightswitch
     */
    public LightSwitch() {
        super(6 * World.CELL_SIZE + 5, 8 * World.CELL_SIZE + 10, 2 * World.CELL_SIZE - 10, World.CELL_SIZE - 20, "LIGHT OFF", 30);
        isOn = false;
    }

    @Override
    public void draw(PApplet surface) {
        super.draw(surface);

        if(isOn){
            setText("LIGHT ON");
            setButtonFillColor(surface.color(72, 150, 101));
        }
        else {
            setText("LIGHT OFF");
            setButtonFillColor(surface.color(7224, 58, 58));
        }
    }

    /**
     * Switches the lightswitch on or off
     */
    public void switchOnOff(){
        isOn = !isOn;
    }

}
