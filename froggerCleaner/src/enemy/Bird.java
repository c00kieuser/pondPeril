package enemy;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

import entity.Lilypad;
import entity.Player;
import main.GamePanel;

public class Bird extends Enemy {

	private BufferedImage fly1,fly2,fly3,fly4,fly5,fly6,fly7,fly8,fly9,fly10,fly11,fly12;
	private BufferedImage warning1, warning2, warning3, warning4;
	boolean active = false;
	Player p;
	private int dir;
	private int warningCount;
	private boolean warning = false;

	public Bird(GamePanel gp, Player p) {
		this.gp = gp;
		spriteNum = 0;
		spriteCounter = 0;
		x = 10;
		y = 10;
		this.p = p;
		getBirdImage();
		cooldown = 3 * 60;

	}

	public void getBirdImage() {
		try {

			fly1=ImageIO.read(getClass().getResourceAsStream("/bird/bird1.png"));
			fly2=ImageIO.read(getClass().getResourceAsStream("/bird/bird2.png"));
			fly3=ImageIO.read(getClass().getResourceAsStream("/bird/bird3.png"));
			fly4=ImageIO.read(getClass().getResourceAsStream("/bird/bird4.png"));
			fly5=ImageIO.read(getClass().getResourceAsStream("/bird/bird5.png"));
			fly6=ImageIO.read(getClass().getResourceAsStream("/bird/bird6.png"));
			fly7=ImageIO.read(getClass().getResourceAsStream("/bird/bird7.png"));
			fly8=ImageIO.read(getClass().getResourceAsStream("/bird/bird8.png"));
			fly9=ImageIO.read(getClass().getResourceAsStream("/bird/bird9.png"));
			fly10=ImageIO.read(getClass().getResourceAsStream("/bird/bird10.png"));
			fly11=ImageIO.read(getClass().getResourceAsStream("/bird/bird11.png"));
			fly12=ImageIO.read(getClass().getResourceAsStream("/bird/bird12.png"));

			warning1 = ImageIO.read(getClass().getResourceAsStream("/dirWarning/dwarning1.png"));
			warning2 = ImageIO.read(getClass().getResourceAsStream("/dirWarning/dwarning2.png"));
			warning3 = ImageIO.read(getClass().getResourceAsStream("/dirWarning/dwarning3.png"));
			warning4 = ImageIO.read(getClass().getResourceAsStream("/dirWarning/dwarning4.png"));
			
			

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void selectTarget() {
		int rand1 = (int) (Math.random() * 3);

		dir = (int) (Math.random() * 2);
		if (rand1 == 0) {
			if (dir == 0) {
				x = 1 * gp.screenWidth/20;
			}
			if (dir == 1) {
				x = 18 * gp.screenWidth/20;
			}

			y = 1 * gp.screenHeight/12;

		}
		if (rand1 == 1) {
			if (dir == 0) {
				x = 1 * gp.screenWidth/20;
			}
			if (dir == 1) {
				x = 18 * gp.screenWidth/20;
			}

			y = 4 * gp.screenHeight/12;
		}
		if (rand1 == 2) {
			if (dir == 0) {
				x = 1 * gp.screenWidth/20;
			}
			if (dir == 1) {
				x = 18 * gp.screenWidth/20;
			}

			y = 7 * gp.screenHeight/12;
		}
	}

	public void reset() {
		active = false;
		warning = false;

		cooldown = 3 * 60;
	}

	public void update() {

		if (cooldown > 0) {
			cooldown--;
			active = false;
			warning = false;
		} else if ((cooldown == 0) && warning == false && active == false) {
			warningCount = (3 * 60);
			selectTarget();
			warning = true;

		} else if (warningCount > 0) {
			warningCount--;
			countdown = (int) (3 * 60);
		} else if (countdown > 0) {
			countdown--;
			active = true;
			warning = false;
			if (countdown == 0) {
				cooldown = (int) (Math.random() * (5 * 60)) + (3 * 60);
				active = false;
				warning = false;
			}
		}
		if (active) {
			if (dir == 0) {
				x += gp.screenWidth/80;
			}
			if (dir == 1) {
				x -= gp.screenWidth/80;
			}

		}

//		
		if (p.getX() > x && (p.getX() < (x + (5 * gp.screenWidth/40)) && active)&&dir==1) {
			if (p.getY() > y && p.getY() < y + (2 * gp.screenHeight/12)) {
				gp.gameState = gp.gameOverState;
			}
		}
		if (p.getX() < x && (p.getX() > (x - (5 * gp.screenWidth/40)) && active)&&dir==0) {
			if (p.getY() > y && p.getY() < y + (2 * gp.screenHeight/12)) {
				gp.gameState = gp.gameOverState;
			}
		}
		if(gp.slings>0&&gp.itemEquipped==2) {
			if (gp.getMouseH().isClicked() && gp.getMouseH().getMouseEvent() != null) {
				if (gp.getMouseH().getMouseX() > x && (gp.getMouseH().getMouseX() < (x + (3 * gp.screenWidth/20)) && active)&&dir==1) {
					if (gp.getMouseH().getMouseY() > y && gp.getMouseH().getMouseY() < y + (2 * gp.screenHeight/12)) {
						countdown=0;
						
						reset();
						
					}
				}
				if (gp.getMouseH().getMouseX() < x && (gp.getMouseH().getMouseX() > (x - (3 * gp.screenWidth/20)) && active)&&dir==0) {
					if (gp.getMouseH().getMouseY() > y && gp.getMouseH().getMouseY() < y + (2 * gp.screenHeight/12)) {
						countdown=0;
						
						reset();
						
					}
				}
			}
		}

		spriteCounter++;
		if (warning) {
			if (spriteCounter > 5) {
				if (spriteNum < 8) {
					spriteNum++;
				} else {
					spriteNum = 1;
				}
				spriteCounter = 0;
			}
		}
		if (active) {
			if(spriteNum<11) {
				spriteNum++;
			}
			else {
				spriteNum=0;
			}
		}

	}

	public void draw(Graphics2D g2) {

		BufferedImage image = null;

//		if (active == true) {
//			if (spriteNum == 0) {
//				image = idle1;
//			}
//			if (spriteNum == 1) {
//				image = idle2;
//			}
//			if (spriteNum == 2) {
//				image = idle3;
//			}
//			if (spriteNum == 3) {
//				image = idle4;
//			}
//			if (spriteNum == 4) {
//				image = idle5;
//			}
//			if (spriteNum == 5) {
//				image = idle6;
//			}
//			if (spriteNum == 6) {
//				image = idle7;
//			}
//		}
//
//		if ((target != null) && (active == true)) {
//			g2.drawImage(image, x + gp.tileSize, y, gp.tileSize, gp.tileSize, null);
//		}

		if (warning) {
			if (spriteNum % 8 == 0) {
				image = warning1;
			}
			if (spriteNum % 8 == 1) {
				image = warning2;
			}
			if (spriteNum % 8 == 2) {
				image = warning3;
			}
			if (spriteNum % 8 == 3) {
				image = warning4;
			}
			if (spriteNum % 8 == 4) {
				image = warning4;
			}
			if (spriteNum % 8 == 5) {
				image = warning3;
			}
			if (spriteNum % 8 == 6) {
				image = warning2;
			}
			if (spriteNum % 8 == 7) {
				image = warning1;
			}


			if (dir == 0) {
				g2.drawImage(image, x, y + gp.screenHeight/12 / 2, 2 * gp.screenWidth/20, 2 * gp.screenHeight/12, null);
			}
			if (dir == 1) {
				g2.drawImage(image, x + (gp.screenWidth/20), (y) + gp.screenHeight/12 / 2, -2 * gp.screenWidth/20, 2 * gp.screenHeight/12, null);
			}

		}
		if (active) {
			if(spriteNum==0) {
				image=fly1;
			}
			if(spriteNum==1) {
				image=fly2;
			}
			if(spriteNum==2) {
				image=fly3;
			}
			if(spriteNum==3) {
				image=fly4;
			}
			if(spriteNum==4) {
				image=fly5;
			}
			if(spriteNum==5) {
				image=fly6;
			}
			if(spriteNum==6) {
				image=fly7;
			}
			if(spriteNum==7) {
				image=fly8;
			}
			if(spriteNum==8) {
				image=fly9;
			}
			if(spriteNum==9) {
				image=fly10;
			}
			if(spriteNum==10) {
				image=fly11;
			}
			if(spriteNum==11) {
				image=fly12;
			}
			
			//g2.setColor(Color.black);
			//g2.fillRect(x, y, 3 * gp.screenWidth/20, 2 * gp.screenHeight/12);
			if (dir==0) {
				g2.drawImage(image,x,y,-3*gp.screenWidth/20,2*gp.screenHeight/12,null);
			}
			if (dir==1) {
				g2.drawImage(image,x,y,3*gp.screenWidth/20,2*gp.screenHeight/12,null);
			}
			
		}

	}

}
