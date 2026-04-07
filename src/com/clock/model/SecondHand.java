package com.clock.model;
import java.awt.Color;

public class SecondHand extends ClockHand {
	public SecondHand(int length) {
		super(length, 2, Color.RED);
	}
	
	@Override 
	public void calculateAngle(int seconds) {
		this.angle = seconds * 6; //360/60 = 6 degrees per sec 
	}

}
