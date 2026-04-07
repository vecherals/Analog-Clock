package com.clock.view;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

public class ClockFace {
	public void draw(Graphics g, int centerX, int centerY, int radius) {
		g.setColor(Color.WHITE);
		g.fillOval(centerX - radius, centerY - radius, 2 * radius, 2 * radius); //white background circle
		
		g.setColor(Color.BLACK);
        g.drawOval(centerX - radius, centerY - radius, 2 * radius, 2 * radius); //border as black outline
        
        g.setFont(new Font("Arial", Font.BOLD, 20)); //draw the numbers
        
        for (int i = 1; i <= 12; i++) {
        	double angle = Math.toRadians(i * 30 - 90);
        	int numberRadius = (int) (radius * 0.85); //smaller radius because numbers needs to be inside the circle
        	int x = (int) (centerX + numberRadius * Math.cos(angle));
            int y = (int) (centerY + numberRadius * Math.sin(angle));
            g.drawString(String.valueOf(i), x - 5, y + 5); //shifting x and y slightly to center the text
        }
	}

}
