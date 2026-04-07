package com.clock.model;
import java.awt.Color;

public class MinuteHand extends ClockHand{
	public MinuteHand(int length) {
		super(length, 4, Color.BLACK);
	}
	
	@Override
	public void calculateAngle(int minutes) {
		this.angle = minutes * 6;
	}

}
