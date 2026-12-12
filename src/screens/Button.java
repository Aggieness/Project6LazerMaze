package screens;

import processing.core.PApplet;
import processing.core.PVector;

import java.awt.geom.Rectangle2D;

/** Models a rectangular button with text in the game screen, will be used on the menu screen. Extends Rectangle2D.Double.
 */
public class Button extends Rectangle2D.Double {

	private String text;
	private int borderColor, textSize, fillColor;
	private boolean visibility;
	private boolean filled;
	
	/** This represents a clickable button with text inside.
	 *
	 * @param x the x-coordinate for the top left corner
	 * @param y the y-coorindate for the top left corner
	 * @param w the width of the button
	 * @param h the height of the button
	 * @param text the text in the button
	 * @param textSize size of text
	 */
	public Button(double x, double y, double w, double h, String text, int textSize) {
		super(x,y,w,h);
		this.text = text;
		borderColor= 0;
		this.textSize = textSize;
		visibility = true;
		filled = false;
	}

	/**
	 *
	 * @param x the x-coordinate for the top left corner
	 * @param y the y-coorindate for the top left corner
	 * @param w the width of the button
	 * @param h the height of the button
	 * @param text the text in the button
	 * @param textSize size of text
	 * @param visibility true if visible, otherwise false
	 */
	public Button(double x, double y, double w, double h, String text, int textSize, boolean visibility) {
		super(x,y,w,h);
		this.text = text;
		borderColor = 0;
		this.textSize = textSize;
		this.visibility = visibility;
		filled = false;
	}
	
	/** This method demonstrates how to draw the button by setting up the drawing style and positioning. 
	 *
	 * @param surface the surface on which to draw the button
	 */
	public void draw(PApplet surface) {
		if(visibility) {
			surface.stroke(borderColor);
			surface.strokeWeight(3);
			if(filled) surface.fill(fillColor);
			else surface.noFill();
			surface.rectMode(PApplet.CORNER);
			surface.rect((float)x, (float)y, (float)width, (float)height, 10, 10, 10, 10);
			surface.fill(borderColor);
			surface.textSize(textSize);
			surface.textAlign(PApplet.CENTER);
			surface.text(text, (float)x+(float)width/2, (float)y+(float)height/2+surface.textAscent()/4);
		}
	}

	/** This method sets the color of the button (the borders and the text)
	 *
	 * @param c the color to set it to
	 */
	public void setColor(int c) {
		borderColor = c;
	}
	
	public void moveTo(PVector p){
		this.x = p.x;
		this.y = p.y;
	}
	/** This method sets the text size for the button
	 * @param s The size of the text
	 */
	public void setTextSize(int s) {
		textSize = s;
	}

	/**
	 *
	 * @param s text
	 */
	public void setText(String s){
		text = s;
	}

	/**
	 *
	 * @param v true if visible, otherwise false
	 */
	public void setVisibility(boolean v) {
		visibility = v;
	}

	/**
	 *
	 * @return true if visible, otherwise false
	 */
	public boolean getVisibility() {
		return visibility;
	}

	/**
	 *
	 * @param color integer representation of a color
	 */
	public void setButtonFillColor(int color){
		fillColor = color;
		filled = true;
	}

	/**
	 *
	 * @return true if filled, otherwise false
	 */
	public boolean getFilled(){
		return filled;
	}
	
}
