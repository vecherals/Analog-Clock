package com.clock.model;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

public abstract class ClockHand {
	protected int length;
	protected int width;
	protected Color color;
	protected double angle;
	
	public ClockHand(int length, int width, Color color) {
		this.length = length;
		this.angle = 0;
		this.color = color;
		this.width = width;
	}
	
	public abstract void calculateAngle(int timeValue); //each hand calculates its angle differently
	
	public void draw(Graphics g, int centerX, int centerY) { 
		double radians = Math.toRadians(angle - 90); //angle-90 because 0 degrees is at 3 o'clock but we need 12 o'clock
		
		int xEnd = (int) (centerX + length * Math.cos(radians));
        int yEnd = (int) (centerY + length * Math.sin(radians));

        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(color);
        g2d.setStroke(new BasicStroke(width)); 
        g2d.drawLine(centerX, centerY, xEnd, yEnd);
	}
}
