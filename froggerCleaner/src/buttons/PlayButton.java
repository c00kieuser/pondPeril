package buttons;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.MouseHandler;


public class PlayButton extends Button {

	private BufferedImage idle1, idle2, idle3, idle4, idle5, idle6;
	

	public PlayButton(GamePanel gp, MouseHandler mouseH) {
		this.gp = gp;
		this.mouseH = mouseH;
		
		x = (8*gp.screenWidth)/20;
		y = (8 * gp.screenHeight)/12;
		getImage();
	}

	public void getImage() {
		try {
			idle1 = ImageIO.read(getClass().getResourceAsStream("/playButton/PBidle1.png"));
			idle2 = ImageIO.read(getClass().getResourceAsStream("/playButton/PBidle2.png"));
			idle3 = ImageIO.read(getClass().getResourceAsStream("/playButton/PBidle3.png"));
			idle4 = ImageIO.read(getClass().getResourceAsStream("/playButton/PBidle4.png"));
			idle5 = ImageIO.read(getClass().getResourceAsStream("/playButton/PBidle5.png"));
			idle6 = ImageIO.read(getClass().getResourceAsStream("/playButton/PBidle6.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void update() {
		
		x = (8*gp.screenWidth)/20;
		y = (8 * gp.screenHeight)/12;
		if (mouseH.isClicked() && mouseH.getMouseEvent() != null) {
			if (mouseH.getMouseEvent().getX() > x && mouseH.getMouseEvent().getX() < x + (4 * gp.screenWidth)/20) {
				if (mouseH.getMouseEvent().getY() > y && mouseH.getMouseEvent().getY() < y + gp.screenHeight/12) {
					gp.reset();
					//gp.saveLoad.load();
					gp.gameState = gp.playState;
					mouseH.setClicked(false);
				}

			}

		}

		spriteCounter++;

		if (spriteCounter > 5) {
			if (spriteNum < 6) {
				spriteNum++;
			} else {
				spriteNum = 0;
			}
			spriteCounter = 0;
		}

	}

	public void draw(Graphics2D g2) {

		BufferedImage image = null;

		if (spriteNum == 0) {
			image = idle1;
		}
		if (spriteNum == 1) {
			image = idle2;
		}
		if (spriteNum == 2) {
			image = idle3;
		}
		if (spriteNum == 3) {
			image = idle4;
		}
		if (spriteNum == 4) {
			image = idle5;
		}
		if (spriteNum == 5) {
			image = idle6;
		}
		if (spriteNum == 6) {
			image = idle1;
		}

		g2.drawImage(image, x, y, (gp.screenWidth * 4)/20, gp.screenHeight/12, null);

	}
}
