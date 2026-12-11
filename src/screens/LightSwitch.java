package screens;

import processing.core.PApplet;

public class LightSwitch extends Button{
    private boolean isOn;
    public LightSwitch() {
        super(400, 700, 80, 80, "OFF", 40);
        isOn = false;
    }

    @Override
    public void draw(PApplet surface) {
        super.draw(surface);

        if(isOn){
            setText("ON");
            setButtonFillColor(surface.color(72, 150, 101));
        }
        else {
            setText("OFF");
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
