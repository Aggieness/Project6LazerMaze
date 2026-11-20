package screens;

import processing.core.PApplet;

import java.awt.geom.Rectangle2D;

/** Models a rectangular button with text in the game screen, will be used on the menu screen. Extends Rectangle2D.Double.
 * @author Agnes Ko
 * @version 5/21/2026
 */
public class Button extends Rectangle2D.Double {

	private String text;
	private int color, textSize;
	private boolean visibility;
	
	/** This represents the a clickable button with text inside. 
	 * 
	 * Lead Coder: Agnes Ko
	 * Last Modified: 5/21/2026
	 * 
	 * @param x the x-coordinate for the top left corner
	 * @param y the y-coorindate for the top left corner
	 * @param w the width of the button
	 * @param h the height of the button
	 * @param text the text in the button
	 */
	public Button(double x, double y, double w, double h, String text) {
		super(x,y,w,h);
		this.text = text;
		color = 255;
		textSize = 32;
		visibility = true;
	}
	
	/** This method demonstrates how to draw the button by setting up the drawing style and positioning. 
	 * 
	 * Lead Coder: Agnes Ko
	 * Last Modified: 5/21/2026
	 * 
	 * @param surface the surface on which to draw the button
	 */
	public void draw(PApplet surface) {
		if(visibility) {
			surface.stroke(color);
			surface.strokeWeight(3);
			surface.noFill();
			surface.rectMode(PApplet.CENTER);
			surface.rect((float)(x+(width/2)), (float)(y+(height/2)), (float)width, (float)height, 10, 10, 10, 10);
			
			surface.fill(color);
			surface.textSize(textSize);
			surface.textAlign(PApplet.CENTER);
			
			surface.text(text, (float)x+(float)width/2, (float)y+(float)height/2+surface.textAscent()/4);
		}
	}
	
	/** This method sets the color of the button
	 * 
	 * Lead Coder: Agnes Ko
	 * Last Modified: 5/21/2026
	 * 
	 * @param c the color to set it to
	 */
	public void setColor(int c) {
		color = c;
	}
	
	public int getColor() {
		return color;
	}
	
	
	/** This method sets the text size for the button
	 * 
	 * Lead Coder: Agnes Ko
	 * Last Modified: 5/21/2026
	 * 
	 * @param s The size of the text
	 */
	public void setTextSize(int s) {
		textSize = s;
	}
	
	public int getTextSize() {
		return textSize;
	}
	
	public String getText() {
		return text;
	}
	
	public void setVisibility(boolean v) {
		visibility = v;
	}
	
	public boolean getVisibility() {
		return visibility;
	}
	
}
