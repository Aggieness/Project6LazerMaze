package screens;

import processing.core.PApplet;

public class LightSwitch extends Button{
    private boolean isOn;
    public LightSwitch(double x, double y, double w, double h, String text, int textSize) {
        super(x, y, w, h, text, textSize);
        isOn = false;
    }

    @Override
    public void draw(PApplet surface) {
        super.draw(surface);
        if(isOn){
            setText("ON");
        }
        else{
            setText("OFF");
        }
    }

    /**
     * Switches the lightswitch on or off
     */
    public void switchOnOff(){
        isOn = !isOn;
    }

}
