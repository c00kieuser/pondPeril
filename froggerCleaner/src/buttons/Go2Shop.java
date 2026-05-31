package buttons;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.MouseHandler;

public class Go2Shop extends Button{
	private BufferedImage store;
	
	public Go2Shop(GamePanel gp,MouseHandler mouseH){
		this.gp = gp;
		this.mouseH = mouseH;
		try {
			store=ImageIO.read(getClass().getResourceAsStream("/buttons/store.png"));
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		x = 4 * gp.screenWidth/20;
		y = 10 * gp.screenHeight/12;
	}
	public void update() {
		x = 10*gp.screenWidth/40;
		y = 21 * gp.screenHeight/24;
		if (mouseH.isClicked() && mouseH.getMouseEvent() != null) {
			if (mouseH.getMouseEvent().getX() > x && mouseH.getMouseEvent().getX() < x + (gp.screenWidth/20)) {
				if (mouseH.getMouseEvent().getY() > y && mouseH.getMouseEvent().getY() < y + gp.screenHeight/12) {
					gp.gameState = gp.shopState;
					mouseH.setClicked(false);
				}

			}

		}
	}
public void draw(Graphics2D g2) {
		

		g2.drawImage(store, x,y,gp.screenWidth/20,gp.screenHeight/12,null);
		


	}
}
