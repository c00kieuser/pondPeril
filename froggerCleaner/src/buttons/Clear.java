package buttons;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.MouseHandler;

public class Clear extends Button{
	private BufferedImage button;
	public Clear(GamePanel gp, MouseHandler mouseH) {
		this.gp=gp;
		this.mouseH=mouseH;
		
		x=(8*gp.screenWidth)/20;
		y=(10*gp.screenHeight)/12;	
		try {
			button=ImageIO.read(getClass().getResourceAsStream("/buttons/trash.png"));
		} catch (IOException e) {
			
			e.printStackTrace();
		}
	}
	
	public void update() {
		
		x = (4*gp.screenWidth)/40;
		y = (21 * gp.screenHeight)/24;
		if (mouseH.isClicked() && mouseH.getMouseEvent() != null) {
			if (mouseH.getMouseEvent().getX() > x && mouseH.getMouseEvent().getX() < x + gp.screenWidth/20) {
				if (mouseH.getMouseEvent().getY() > y && mouseH.getMouseEvent().getY() < y + gp.screenHeight/12) {
					gp.saveLoad.clear();
					mouseH.setClicked(false);
					
				}

			}

		}
	}
	
	public void draw(Graphics2D g2) {
		g2.drawImage(button, x, y, gp.screenWidth/20, gp.screenHeight/12, null);
		
		
	}
	
}
