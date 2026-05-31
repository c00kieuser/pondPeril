package buttons;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.MouseHandler;

public class Buy extends Button{
	
	private BufferedImage power1,power2,power3,power4;
	
	public Buy(GamePanel gp, MouseHandler mouseH) {
		this.gp=gp;
		this.mouseH=mouseH;
		try {
			
			power1=ImageIO.read(getClass().getResourceAsStream("/powerUps/power2.png"));
			power2=ImageIO.read(getClass().getResourceAsStream("/powerUps/power3.png"));
			power3=ImageIO.read(getClass().getResourceAsStream("/powerUps/power4.png"));
			power4=ImageIO.read(getClass().getResourceAsStream("/powerUps/power5.png"));
		} catch (IOException e) {
			
			e.printStackTrace();
		}
	}
	
	public void update() {
		x = 5 * gp.screenWidth/20;
		y = 4 * gp.screenHeight/12;
		if (mouseH.isClicked() && mouseH.getMouseEvent() != null) {
			if (mouseH.getMouseEvent().getX() > x && mouseH.getMouseEvent().getX() < x + (10*gp.screenWidth/20)) {
				if (mouseH.getMouseEvent().getY() > y && mouseH.getMouseEvent().getY() < y + gp.screenHeight/12) {
					if(gp.fireFlies>=1) {
						gp.fireFlies--;
						gp.gloves++;
					}
					mouseH.setClicked(false);
				}
				if (mouseH.getMouseEvent().getY() > y+gp.screenHeight/12 && mouseH.getMouseEvent().getY() < y + 2*gp.screenHeight/12) {
					if(gp.fireFlies>=2) {
						gp.fireFlies-=2;
						gp.slings++;
					}
					mouseH.setClicked(false);
				}
				if (mouseH.getMouseEvent().getY() > y+2*gp.screenHeight/12 && mouseH.getMouseEvent().getY() < y + 3*gp.screenHeight/12) {
					if(gp.fireFlies>=3) {
						gp.fireFlies-=3;
						gp.tnts++;
					}
					mouseH.setClicked(false);
				}
				if (mouseH.getMouseEvent().getY() > y+3*gp.screenHeight/12 && mouseH.getMouseEvent().getY() < y + 4*gp.screenHeight/12) {
					if(gp.fireFlies>=1) {
						gp.fireFlies--;
						gp.batts++;
					}
					mouseH.setClicked(false);
				}

			}

		}
	}
	public void draw(Graphics2D g2) {
		g2.drawImage(power1, x,y,gp.screenWidth/20,gp.screenHeight/12,null);
		g2.drawImage(power2, x,y+gp.screenHeight/12,gp.screenWidth/20,gp.screenHeight/12,null);
		g2.drawImage(power3, x,y+2*gp.screenHeight/12,gp.screenWidth/20,gp.screenHeight/12,null);
		g2.drawImage(power4, x,y+3*gp.screenHeight/12,gp.screenWidth/20,gp.screenHeight/12,null);
	}
	
	
}
