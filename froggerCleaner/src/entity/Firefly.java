package entity;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

import main.GamePanel;

public class Firefly extends Entity {

	BufferedImage idle1, idle2, idle3, idle4, idle5, idle6, idle7;
	int cooldown, spriteCounter, spriteNum;
	Player p;
	private boolean active = false;
	Lilypad target;

	public Firefly(GamePanel gp, ArrayList<Lilypad> lilies, Player p) {
		this.gp = gp;
		this.lilies = lilies;
		x = 10;
		y = 10;
		this.p = p;
		getFireImage();
		cooldown = 2 * 60;

	}

	public void getFireImage() {
		try {
			idle1 = ImageIO.read(getClass().getResourceAsStream("/firefly/firefly1.png"));
			idle2 = ImageIO.read(getClass().getResourceAsStream("/firefly/firefly2.png"));
			idle3 = ImageIO.read(getClass().getResourceAsStream("/firefly/firefly3.png"));
			idle4 = ImageIO.read(getClass().getResourceAsStream("/firefly/firefly4.png"));
			idle5 = ImageIO.read(getClass().getResourceAsStream("/firefly/firefly5.png"));
			idle6 = ImageIO.read(getClass().getResourceAsStream("/firefly/firefly6.png"));
			idle7 = ImageIO.read(getClass().getResourceAsStream("/firefly/firefly7.png"));

		} catch (IOException e) {

			e.printStackTrace();
		}
	}

	public void selectTarget() {

		int rand1 = (int) (Math.random() * lilies.size());
		if (lilies.get(rand1).getJumped() == false) {
			target = lilies.get(rand1);
			x = target.getX();
			y = target.getY();
		}

	}

	public void update() {
		if (cooldown > 1) {
			cooldown--;
			active = false;
		} else if(target==null){
			selectTarget();
			active = true;
		}

		if(active&&p.getX()==x&&p.getY()==y) {
			gp.fireFlies++;
			cooldown=(int)((Math.random()*4)+2)*60;
			active=false;
			target=null;
		}
		spriteCounter++;

		if (spriteCounter > 5) {
			if (spriteNum < 7) {
				spriteNum++;
			} else {
				spriteNum = 0;
			}
			spriteCounter = 0;
		}
	}

	public void draw(Graphics2D g2) {
		BufferedImage image=null;
		if(active) {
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
				image = idle7;
			}
			if ((target != null) && (active == true)) {
				g2.drawImage(image, x, y, gp.tileSize, gp.tileSize, null);
			}
		}
	}
}
