package com.clock.model;
import java.awt.Color;

public class HourHand extends ClockHand {
	private int currentMinute; 
	
	public HourHand(int length) {
		super(length, 6, Color.BLACK);
	}
	
	public void setMinute(int minute) {
		this.currentMinute = minute;
	}
	
	@Override
	public void calculateAngle(int hours) {
		this.angle = (hours % 12) * 30 + (currentMinute * 0.5); //360/12 = 30 degrees per hr, we add (currentMinute * 0.5) to move the hand slightly as minutes pass
		
	}
}
