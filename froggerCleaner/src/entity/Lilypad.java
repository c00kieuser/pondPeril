package entity;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

import main.GamePanel;

public class Lilypad extends Entity {

	Player p;
	private boolean canJumpTo, jumped, ind = false;
	private int counter, rand1, rand2;
	private BufferedImage idle1, idle2, idle3, idle4, idle5;
	private int spriteNum, spriteCounter = 0;

	public Lilypad(GamePanel gp, int x, int y, Player p) {
		this.gp = gp;
		this.x = x;
		this.y = y;
		this.p = p;
		counter = 0;
		canJumpTo = false;
		jumped = false;
		ind = false;
		generate();
		getLilyImage();

	}

	public void getLilyImage() {
		try {

			idle1 = ImageIO.read(getClass().getResourceAsStream("/lilies/lilypadM1.png"));
			idle2 = ImageIO.read(getClass().getResourceAsStream("/lilies/lilypadM2.png"));
			idle3 = ImageIO.read(getClass().getResourceAsStream("/lilies/lilypadM3.png"));
			idle4 = ImageIO.read(getClass().getResourceAsStream("/lilies/lilypadM4.png"));
			idle5 = ImageIO.read(getClass().getResourceAsStream("/lilies/lilypadM5.png"));

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	// GETTERS AND SETTERS

	public boolean getCJT() {
		return canJumpTo;
	}

	public void setCJT(boolean canJumpTo) {
		this.canJumpTo = canJumpTo;
	}

	public boolean getJumped() {
		return jumped;
	}

	public void setJumped(boolean jumped) {
		this.jumped = jumped;
	}

	public boolean getInd() {
		return ind;
	}

	public void setInd(boolean ind) {
		this.ind = ind;
	}

	// RANDOMLY GENERATE LILYCODES

	public void generate() {

		rand1 = (int) (Math.random() * 4) + 1;
		rand2 = (int) (Math.random() * 4) + 1;

		if (rand1 == 1) {
			slot1 = "W";
		}
		if (rand1 == 2) {
			slot1 = "A";
		}
		if (rand1 == 3) {
			slot1 = "S";
		}
		if (rand1 == 4) {
			slot1 = "D";
		}
		if (rand2 == 1) {
			slot2 = "W";
		}
		if (rand2 == 2) {
			slot2 = "A";
		}
		if (rand2 == 3) {
			slot2 = "S";
		}
		if (rand2 == 4) {
			slot2 = "D";
		}

	}

	// UPDATE N DRAW

	public void update() {
		if (p.getX() == x && p.getY() == y) {
			resetCode();
			setJumped(true);
			if (counter == 0) {
				counter++;
			}

		} else if (counter == 1) {
			generate();
			setJumped(false);
			counter = 0;
		}
		spriteCounter++;

		if (spriteCounter > 5) {
			if (spriteNum < 4) {
				spriteNum++;
			} else {
				spriteNum = 0;
			}
			spriteCounter = 0;
		}

	}

	public void draw(Graphics2D g2) {
//		g2.setColor(Color.getHSBColor(.327f, 1f, .4f));
//		g2.fillRect(x,y,gp.tileSize,gp.tileSize);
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
		
		g2.drawImage(image, x, y, gp.screenWidth/20, gp.screenHeight/12, null);
		g2.setColor(Color.white);
		g2.setFont(new Font("Arial", Font.BOLD, 14));
		if (getSlot1() != null || getSlot2() != null) {
			g2.drawString(getSlot1() + " " + getSlot2(), x + (gp.screenWidth / 80), y + gp.screenHeight/12+15);
		}
	}
}
