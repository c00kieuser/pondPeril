package buttons;


import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.MouseHandler;


public class Retry extends Button {

	// variables for iamges private BufferedImage idle1, idle2, idle3, idle4, idle5, idle6;
	
	private BufferedImage button;
	public Retry(GamePanel gp, MouseHandler mouseH) {
		this.gp = gp;
		this.mouseH = mouseH;
		try {
			button=ImageIO.read(getClass().getResourceAsStream("/buttons/retry.png"));
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		x = 4 * gp.screenWidth/20;
		y = 10 * gp.screenHeight/12;
	}

	public void update() {
		x = 5 * gp.screenWidth/20;
		y = 10 * gp.screenHeight/12;
		if (mouseH.isClicked() && mouseH.getMouseEvent() != null) {
			if (mouseH.getMouseEvent().getX() > x && mouseH.getMouseEvent().getX() < x + (gp.screenWidth/20)) {
				if (mouseH.getMouseEvent().getY() > y && mouseH.getMouseEvent().getY() < y + gp.screenHeight/12) {
					gp.reset();
					gp.saveLoad.save();
					gp.gameState = gp.playState;
					mouseH.setClicked(false);
				}

			}

		}
	}

	public void draw(Graphics2D g2) {
		

		g2.drawImage(button, x,y,gp.screenWidth/20,gp.screenHeight/12,null);
		

		

	}
}
