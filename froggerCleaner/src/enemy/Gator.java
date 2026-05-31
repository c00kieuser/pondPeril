package enemy;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

import main.GamePanel;
import entity.Lilypad;
import entity.Player;

public class Gator extends Enemy {

	ArrayList<Lilypad> lilies = new ArrayList<Lilypad>();
	Lilypad target;
	private BufferedImage idle1, idle2, idle3, idle4, idle5, idle6, idle7;
	boolean active = false;
	Player p;

	public Gator(GamePanel gp, ArrayList<Lilypad> lilies, Player p) {
		this.gp = gp;
		this.lilies = lilies;
		x = 10;
		y = 10;
		this.p = p;
		getGatorImage();
		cooldown = 2 * 60;

	}
	public void setDefaults() {
		cooldown = 2 * 60;
		
	}

	public Lilypad getTarget() {
		return target;
	}

	public boolean getActive() {
		return active;
	}

	public void getGatorImage() {
		try {

			idle1 = ImageIO.read(getClass().getResourceAsStream("/frog/gator/gatorIdle1.png"));
			idle2 = ImageIO.read(getClass().getResourceAsStream("/frog/gator/gatorIdle2.png"));
			idle3 = ImageIO.read(getClass().getResourceAsStream("/frog/gator/gatorIdle3.png"));
			idle4 = ImageIO.read(getClass().getResourceAsStream("/frog/gator/gatorIdle4.png"));
			idle5 = ImageIO.read(getClass().getResourceAsStream("/frog/gator/gatorIdle5.png"));
			idle6 = ImageIO.read(getClass().getResourceAsStream("/frog/gator/gatorIdle6.png"));
			idle7 = ImageIO.read(getClass().getResourceAsStream("/frog/gator/gatorIdle7.png"));

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void comeAlive() {

		selectTarget();
		active = true;

		cooldown = (int) (Math.random() * (5 * 60)) + (5 * 60);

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
		} else if (countdown == 0) {
			countdown = (int) (Math.random() * (5 * 60)) + (3 * 60);
			selectTarget();
		} else if (countdown > 0) {
			countdown--;
			active = true;
			if (countdown == 0) {
				cooldown = (int) (Math.random() * (5 * 60)) + (3 * 60);
				active = false;
			}
		}
		if (target != null && active) {
			
			if(target.getJumped()&&((gp.itemEquipped==1)&&(gp.gloves>0))) {
				active=false;
				countdown=0;
				cooldown = (int) (Math.random() * (5 * 60)) + (3 * 60);
				gp.gloves--;
				
			}
			else if(target.getJumped()) {
				gp.gameState=gp.gameOverState;
			}
		}
		spriteCounter++;

		if (spriteCounter > 5) {
			if (spriteNum < 6) {
				spriteNum++;
			} else {
				spriteNum = 4;
			}
			spriteCounter = 0;
		}

	}

	public void draw(Graphics2D g2) {

		BufferedImage image = null;

		if (active == true) {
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
		}

		if ((target != null) && (active == true)) {
			g2.drawImage(image, x + gp.screenWidth/20, y, gp.screenWidth/20, gp.screenHeight/12, null);
		}

	}

}
