package com.clock.ui;
import javax.swing.JFrame;
import com.clock.view.ClockPanel;

public class ClockWindow extends JFrame {
	public ClockWindow() {
		setTitle("Analog Clock Project");
		ClockPanel panel = new ClockPanel();
		add(panel);
		
		setSize(600, 600);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        setLocationRelativeTo(null); 
        setVisible(true);
	}
	public static void main(String[] args) {
        new ClockWindow();

}
}
