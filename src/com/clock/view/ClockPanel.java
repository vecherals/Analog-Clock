package com.clock.view;
import java.awt.Graphics;
import java.time.LocalTime;
import javax.swing.JPanel;
import com.clock.model.ClockHand;
import com.clock.model.HourHand;
import com.clock.model.MinuteHand;
import com.clock.model.SecondHand;

public class ClockPanel extends JPanel implements Runnable {
	private ClockFace face;
	private HourHand hourHand;
	private MinuteHand minuteHand;
	private SecondHand secondHand;
	private Thread animationThread;
	
	public ClockPanel() {
		face = new ClockFace();
		hourHand = new HourHand(100);
		minuteHand = new MinuteHand(140);
		secondHand = new SecondHand(150);
		animationThread = new Thread(this);
		animationThread.start();
	}
	
	@Override
	public void run() {
		while(true) {
			try {
				LocalTime now = LocalTime.now(); 
				secondHand.calculateAngle(now.getSecond());
                minuteHand.calculateAngle(now.getMinute());
                hourHand.setMinute(now.getMinute());
                hourHand.calculateAngle(now.getHour());
                repaint();
                Thread.sleep(1000);
			} catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
	
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		int w = getWidth();
        int h = getHeight();
        int centerX = w / 2;
        int centerY = h / 2; 
        int radius = Math.min(centerX, centerY) - 20; //calculating radius based on the smaller dimension to keep it circular
        
        face.draw(g, centerX, centerY, radius);
        
        hourHand = new HourHand((int)(radius*0.50));
        minuteHand = new MinuteHand((int)(radius*0.75));
        secondHand = new SecondHand((int)(radius*0.85));
        
        LocalTime now = LocalTime.now();
        hourHand.setMinute(now.getMinute());
        hourHand.calculateAngle(now.getHour());
        minuteHand.calculateAngle(now.getMinute());
        secondHand.calculateAngle(now.getSecond());
        hourHand.draw(g, centerX, centerY);
        minuteHand.draw(g, centerX, centerY);
        secondHand.draw(g, centerX, centerY);
	}

}
