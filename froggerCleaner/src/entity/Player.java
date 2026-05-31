package entity;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

import main.KeyHandler;

import main.GamePanel;
import enemy.Gator;

public class Player extends Entity {

	//VARIABLES NEEDED
	
	KeyHandler keyH;
	private boolean changed=false;
	private boolean still;
	private BufferedImage idle1,idle2,idle3,idle4,idle5,idle6,idle7,idle8;
	private BufferedImage jump1,jump2,jump3,jump4,jump5,jump6,jump7,jump8,jump9,jump10,jump11,jump12;
	private int spriteNum,spriteCounter=0;
	int x2,y2;
	
	
	//CLASS CONSTRUCTOR
	
	public Player(GamePanel gp, KeyHandler keyH, ArrayList<Lilypad> lilies) {
		this.lilies = lilies;
		this.gp = gp;
		this.keyH = keyH;
		x = (13 * gp.screenWidth)/40;
		y = (5 * gp.screenHeight)/12;
		x2=x;
		y2=y;
		slot1 = null;
		slot2 = null;
		still=true;
		
		getPlayerImage();
	}
	public void setDefaults() {
		x = (13 * gp.screenWidth)/40;
		y = (5 * gp.screenHeight)/12;
		x2=x;
		y2=y;
		slot1 = null;
		slot2 = null;
		still=true;
	}
	
	
	public void getPlayerImage() {
		try {
			
			
			idle1=ImageIO.read(getClass().getResourceAsStream("/frog/idleFrog/myBaby1.png"));
			idle2=ImageIO.read(getClass().getResourceAsStream("/frog/idleFrog/myBaby2.png"));
			idle3=ImageIO.read(getClass().getResourceAsStream("/frog/idleFrog/myBaby3.png"));
			idle4=ImageIO.read(getClass().getResourceAsStream("/frog/idleFrog/myBaby4.png"));
			idle5=ImageIO.read(getClass().getResourceAsStream("/frog/idleFrog/myBaby5.png"));
			idle6=ImageIO.read(getClass().getResourceAsStream("/frog/idleFrog/myBaby6.png"));
			idle7=ImageIO.read(getClass().getResourceAsStream("/frog/idleFrog/myBaby7.png"));
			idle8=ImageIO.read(getClass().getResourceAsStream("/frog/idleFrog/myBaby8.png"));
			
			jump1=ImageIO.read(getClass().getResourceAsStream("/jumping/jumpinFrog1.png"));
			jump2=ImageIO.read(getClass().getResourceAsStream("/jumping/jumpinFrog2.png"));
			jump3=ImageIO.read(getClass().getResourceAsStream("/jumping/jumpinFrog3.png"));
			jump4=ImageIO.read(getClass().getResourceAsStream("/jumping/jumpinFrog4.png"));
			jump5=ImageIO.read(getClass().getResourceAsStream("/jumping/jumpinFrog5.png"));
			jump6=ImageIO.read(getClass().getResourceAsStream("/jumping/jumpinFrog6.png"));
			jump7=ImageIO.read(getClass().getResourceAsStream("/jumping/jumpinFrog7.png"));
			jump8=ImageIO.read(getClass().getResourceAsStream("/jumping/jumpinFrog8.png"));
			jump9=ImageIO.read(getClass().getResourceAsStream("/jumping/jumpinFrog9.png"));
			jump10=ImageIO.read(getClass().getResourceAsStream("/jumping/jumpinFrog10.png"));
			jump11=ImageIO.read(getClass().getResourceAsStream("/jumping/jumpinFrog11.png"));
			jump12=ImageIO.read(getClass().getResourceAsStream("/jumping/jumpinFrog12.png"));
			
			
		}catch(IOException e) {
			e.printStackTrace();
		}
	}
	
	//EDITCODEINPUT
	
	public void editCode(String z) {
		if (slot1 == null) {
			slot1 = z;
		} else if (slot2 == null) {
			slot2 = z;
			for (Lilypad l : lilies) {

				if (l.getSlot1() == slot1 && l.getSlot2() == slot2) {

					if (l.getCJT() == true) {
						x2 = l.getX();
						y2 = l.getY();
						still=false;
						spriteNum=0;

						for (Lilypad li : lilies) {
							li.setCJT(false);
						}
					}

				}
			}
			resetCode();
		}
	}

	

	public void updateCJT(Lilypad l, Lilypad i) {
		if (l.getJumped() == true) {
			i.setCJT(true);
		}
	}

	public void trulyUCJT() {
		
		for(Lilypad l:lilies) {
			l.setCJT(false);
		}
		
		for (Lilypad l : lilies) {
			if (l == lilies.get(0)) {
				updateCJT(l, lilies.get(3));
			}
			if (l == lilies.get(1)) {
				updateCJT(l, lilies.get(3));
				updateCJT(l, lilies.get(4));
			}
			if (l == lilies.get(2)) {
				updateCJT(l, lilies.get(4));
			}
			if (l == lilies.get(3)) {
				updateCJT(l, lilies.get(0));
				updateCJT(l, lilies.get(1));
				updateCJT(l, lilies.get(5));
				updateCJT(l, lilies.get(6));
			}
			if (l == lilies.get(4)) {
				updateCJT(l, lilies.get(1));
				updateCJT(l, lilies.get(2));
				updateCJT(l, lilies.get(6));
				updateCJT(l, lilies.get(7));
			}
			if (l == lilies.get(5)) {
				updateCJT(l, lilies.get(3));
			}
			if (l == lilies.get(6)) {
				updateCJT(l, lilies.get(3));
				updateCJT(l, lilies.get(4));
			}
			if (l == lilies.get(7)) {
				updateCJT(l, lilies.get(4));
			}
		}
	}
	public void update() {
		
			trulyUCJT();
			if (x > x2) {
				x -= gp.screenWidth/(20*12);
			}
			if (x < x2) {
				x += gp.screenWidth/(20*12);
			}
			if (y > y2) {
				y -= gp.screenHeight/(12*12);
			}
			if (y < y2) {
				y += gp.screenHeight/(12*12);
			}
			if ((x2-10<x) && (x<x2+10)) {
				x=x2;
			}
			if ((y2-10<y) && (y<y2+10)) {
				y=y2;
			}
			if ((x==x2) && (y==y2)) {
				still = true;
			}
			if (keyH.upPressed == true) {

				if (changed == false) {
					editCode("W");
					changed = true;
				}
			}

			else if (keyH.downPressed == true) {
				if (changed == false) {
					editCode("S");
					changed = true;
				}
			}

			else if (keyH.leftPressed == true) {
				if (changed == false) {
					editCode("A");
					changed = true;
				}
			}

			else if (keyH.rightPressed == true) {
				if (changed == false) {
					editCode("D");
					changed = true;
				}
			} else {
				changed = false;
			}
			spriteCounter++;
			if (still) {
				if (spriteCounter > 5) {
					if (spriteNum < 8) {
						spriteNum++;
					} else {
						spriteNum = 0;
					}
					spriteCounter = 0;
				}
			} else {
				if (spriteCounter > 7) {
					if (spriteNum < 12) {
						spriteNum++;
					} else {
						spriteNum = 0;
					}
					spriteCounter = 0;
				}
			} 
		
		
	}

	public void draw(Graphics2D g2) {
//		g2.setColor(Color.green);
//		g2.fillRect(x, y, gp.tileSize, gp.tileSize);
		
		BufferedImage image=null;
		if(still) {
			if(spriteNum==0) {
				image =idle1;
			}
			if(spriteNum==1) {
				image =idle2;
			}
			if(spriteNum==2) {
				image =idle3;
			}
			if(spriteNum==3) {
				image =idle4;
			}
			if(spriteNum==4) {
				image =idle5;
			}
			if(spriteNum==5) {
				image =idle6;
			}
			if(spriteNum==6) {
				image =idle7;
			}
			if(spriteNum==7) {
				image =idle8;
				spriteNum=0;
			}
			
		}
		else {
			if(spriteNum==0) {
				image =jump1;
			}
			if(spriteNum==1) {
				image =jump2;
			}
			if(spriteNum==2) {
				image =jump3;
			}
			if(spriteNum==3) {
				image =jump4;
			}
			if(spriteNum==4) {
				image =jump5;
			}
			if(spriteNum==5) {
				image =jump6;
			}
			if(spriteNum==6) {
				image =jump7;
			}
			if(spriteNum==7) {
				image =jump8;
				spriteNum=0;
			}
			if(spriteNum==8) {
				image =jump9;
			}
			if(spriteNum==9) {
				image =jump10;
			}
			if(spriteNum==10) {
				image =jump11;
			}
			if(spriteNum==11) {
				image =jump12;
			}
		}
		g2.drawImage(image, x, y, gp.screenWidth/20, gp.screenHeight/12, null);
		g2.setColor(Color.white);
		if (getSlot1() != null || getSlot2() != null) {
			g2.drawString(getSlot1()+" "+getSlot2(), x+(gp.screenWidth/80), y+(gp.screenHeight/12)+15);
		}
		

	}

}
