package buttons;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.MouseHandler;

public class Back2Menu extends Button{
	private BufferedImage button;
	public Back2Menu(GamePanel gp, MouseHandler mouseH) {
		this.gp=gp;
		this.mouseH=mouseH;
		
		x=8*gp.screenWidth/20;
		y=9*gp.screenHeight/12;
		try {
			button=ImageIO.read(getClass().getResourceAsStream("/buttons/menu.png"));
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		
	}
public void update() {
		if(gp.getState()==3) {
			x=7*gp.screenWidth/20;
			y=10*gp.screenHeight/12;
		}
		if(gp.getState()==2) {
			x=9*gp.screenWidth/20;
			y=6*gp.screenHeight/12;
		}
		
		if (mouseH.isClicked() && mouseH.getMouseEvent() != null) {
			if (mouseH.getMouseEvent().getX() > x && mouseH.getMouseEvent().getX() < x + gp.screenWidth/20) {
				if (mouseH.getMouseEvent().getY() > y && mouseH.getMouseEvent().getY() < y + gp.screenHeight/12) {
					gp.setState(0);
					
					mouseH.setMouseEvent(null);
				}

			}

		}
	}
	
	public void draw(Graphics2D g2) {
		g2.drawImage(button,x,y,gp.screenWidth/20,gp.screenHeight/12,null);
		
	}
}
