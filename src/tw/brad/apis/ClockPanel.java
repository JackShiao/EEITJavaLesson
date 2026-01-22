package tw.brad.apis;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Shape;
import java.awt.Stroke;
import java.time.LocalTime;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;

import javax.swing.JPanel;

public class ClockPanel extends JPanel{
	private int x, y, length;
	private double angle;
	
    public ClockPanel() {
    	setBackground(Color.WHITE);;
    	Timer timer = new Timer();
    	timer.schedule(new TimerTask() {
			@Override
			public void run() {
				repaint();
			}
		}, 0, 1000);
    }
    
    @Override
    protected void paintComponent(Graphics g) {
    	super.paintComponent(g);
    	Graphics2D g2d = (Graphics2D) g;
    	int radius = Math.min(getWidth(), getHeight()) / 2 - 10 ;
    	int centerX = getWidth()/2;
    	int centerY = getHeight()/2;
    	
    	// 時鐘框架
    	x = getWidth()/2 - radius;
    	y = getHeight()/2 - radius;
    	g2d.setStroke(new BasicStroke(2));
    	g2d.drawOval(x, y, radius*2, radius*2);
    	g2d.fillOval(centerX-5, centerY-5, 12, 12);
    	
    	// 大刻度
    	for (int i = 0; i < 12; i++) {
			angle = Math.toRadians(i*30-90);
			int x1 = (int)(centerX + Math.cos(angle) * (radius - 10));
			int y1 = (int)(centerY + Math.sin(angle) * (radius - 10));
			
			int x2 = (int)(centerX + Math.cos(angle) * radius);
			int y2 = (int)(centerY + Math.sin(angle) * radius);
			
			
			g2d.setStroke(new BasicStroke(2));
			g2d.drawLine(x1, y1, x2, y2);
		}
    	// 小刻度
    	for (int i = 0; i < 60; i++) {
    		angle = Math.toRadians(i*6-90);
    		int x1 = (int)(centerX + Math.cos(angle) * (radius - 5));
    		int y1 = (int)(centerY + Math.sin(angle) * (radius - 5));
    		
    		int x2 = (int)(centerX + Math.cos(angle) * radius);
    		int y2 = (int)(centerY + Math.sin(angle) * radius);
    		
    		g2d.setStroke(new BasicStroke(1));
    		g2d.drawLine(x1, y1, x2, y2);
    	}
    	
    	// 時間數字
    	for (int i = 0; i < 12; i++) {
    		angle = Math.toRadians(i*30-90);
    		String nub = (i==0) ? "12" : String.valueOf(i);
    		
			int tx = (int)((centerX + Math.cos(angle) * (radius - 30)) - 10);
    		int ty = (int)((centerY + Math.sin(angle) * (radius - 30)) + 5);
    		
    		g2d.setFont(new Font(nub, Font.BOLD, 24));
    		g2d.drawString(nub, tx, ty);
    	}
    	
    	// 秒針
    	int lsec = LocalTime.now().getSecond();
    	angle = Math.toRadians(lsec * 6 - 90);
    	length = (int) (radius * 0.8);
    	int sx = (int) (centerX + Math.cos(angle) * length);
    	int sy = (int) (centerY + Math.sin(angle) * length);
    	
    	g2d.setColor(Color.BLACK);
    	g2d.setStroke(new BasicStroke(1));
    	g2d.drawLine(centerX, centerY, sx, sy);
    	
    	// 分針
    	int lmin = LocalTime.now().getMinute();
    	angle = Math.toRadians(lmin * 6 - 90);
    	length = (int) (radius * 0.7);
    	int mx = (int) (centerX + Math.cos(angle) * length);
    	int my = (int) (centerY + Math.sin(angle) * length);
    	
    	g2d.setColor(Color.BLACK);
    	g2d.setStroke(new BasicStroke(3));
    	g2d.drawLine(centerX, centerY, mx, my);
    	
    	
    	// 時針
    	int lhr = LocalTime.now().getHour();
    	
    	angle = Math.toRadians((lhr + (double)lmin/60) * 30 - 90);
    	length = (int) (radius * 0.5);
    	int hx = (int) (centerX + Math.cos(angle) * length);
    	int hy = (int) (centerY + Math.sin(angle) * length);
    	
    	g2d.setColor(Color.BLACK);
    	g2d.setStroke(new BasicStroke(8));
    	g2d.drawLine(centerX, centerY, hx, hy);
    }
}
