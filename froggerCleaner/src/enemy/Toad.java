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

public class Toad extends Enemy {

	private Player p;
	private Lilypad[] targetList = new Lilypad[3];
	private ArrayList<Lilypad> lilies;
	private boolean warning, active = false;
	private boolean pass1,pass2,pass3=false;
	private int warningCount = 0;
	private int location;
	//images starting with idle
	private BufferedImage idle1, idle2, idle3, idle4, idle5, idle6, idle7, idle8,
	//tongue left, working for locations 0&1 tl01T# tongue left locs and tag is the naming convention
	tl01T1, tl01T2, tl01T3, tl01T4, tl01T5, tl01T6, tl01T7, tl01T8,
	tl01T9, tl01T10, tl01T11, tl01T12, tl01T13, tl01T14, tl01T15,
	//tongue middle working for locations 0&1 tm01T
	tm01T1,
	tm01T2, tm01T3, tm01T4, tm01T5, tm01T6, tm01T7, tm01T8, tm01T9,
	tm01T10, tm01T11, tm01T12, tm01T13, tm01T14, tm01T15, tm01T16,
	//tongue right working for loc 0n1 tr01T
	tr01T1,
	tr01T2, tr01T3, tr01T4, tr01T5, tr01T6, tr01T7, tr01T8, tr01T9,
	tr01T10, tr01T11, tr01T12, tr01T13, tr01T14, tr01T15, tr01T16,
	//tongue down loc5 td5T#;
	td5T1,td5T2,td5T3,td5T4,td5T5,td5T6,td5T7,td5T8,td5T9,td5T10,td5T11,td5T12,td5T13,td5T14,td5T15,td5T16,
	//tongue side loc5
	ts5T1,ts5T2,ts5T3,ts5T4,ts5T5,ts5T6,ts5T7,ts5T8,ts5T9,ts5T10,ts5T11,ts5T12,ts5T13,ts5T14,ts5T15,ts5T16,
	//tongue up loc5
	tu5T1,tu5T2,tu5T3,tu5T4,tu5T5,tu5T6,tu5T7,tu5T8,tu5T9,tu5T10,tu5T11,tu5T12,tu5T13,tu5T14,tu5T15,tu5T16,
	ass1,ass2,ass3,ass4,ass5,ass6,ass7,ass8,
	//locs3n4
	tl34T1, tl34T2, tl34T3, tl34T4, tl34T5, tl34T6, tl34T7, tl34T8,
	tl34T9, tl34T10, tl34T11, tl34T12, tl34T13, tl34T14, tl34T15,tl34T16,
	
	tm34T1, tm34T2, tm34T3, tm34T4, tm34T5, tm34T6, tm34T7, tm34T8,
	tm34T9, tm34T10, tm34T11, tm34T12, tm34T13, tm34T14, tm34T15,tm34T16,
	
	tr34T1, tr34T2, tr34T3, tr34T4, tr34T5, tr34T6, tr34T7, tr34T8,
	tr34T9, tr34T10, tr34T11, tr34T12, tr34T13, tr34T14, tr34T15,tr34T16,
	warning1,warning2,warning3,warning4,warning5,warning6,warning7,warning8;
	private int sx, sy;

	public Toad(GamePanel gp, ArrayList<Lilypad> lilies, Player p) {
		this.gp = gp;
		this.lilies = lilies;
		x = 10;
		y = 10;
		this.p = p;

		cooldown =1*60;
		
		getToadImage();
		

	}

	public void getToadImage() {
		try {

			idle1 = ImageIO.read(getClass().getResourceAsStream("/toad/idles/toadI1.png"));
			idle2 = ImageIO.read(getClass().getResourceAsStream("/toad/idles/toadI2.png"));
			idle3 = ImageIO.read(getClass().getResourceAsStream("/toad/idles/toadI3.png"));
			idle4 = ImageIO.read(getClass().getResourceAsStream("/toad/idles/toadI4.png"));
			idle5 = ImageIO.read(getClass().getResourceAsStream("/toad/idles/toadI5.png"));
			idle6 = ImageIO.read(getClass().getResourceAsStream("/toad/idles/toadI6.png"));
			idle7 = ImageIO.read(getClass().getResourceAsStream("/toad/idles/toadI7.png"));
			idle8 = ImageIO.read(getClass().getResourceAsStream("/toad/idles/toadI8.png"));
			
			tl01T1= ImageIO.read(getClass().getResourceAsStream("/toad/tl01/toadI9.png"));
			tl01T2= ImageIO.read(getClass().getResourceAsStream("/toad/tl01/toadI10.png"));
			tl01T3= ImageIO.read(getClass().getResourceAsStream("/toad/tl01/toadI11.png"));
			tl01T4= ImageIO.read(getClass().getResourceAsStream("/toad/tl01/toadI12.png"));
			tl01T5= ImageIO.read(getClass().getResourceAsStream("/toad/tl01/toadI13.png"));
			tl01T6= ImageIO.read(getClass().getResourceAsStream("/toad/tl01/toadI14.png"));
			tl01T7= ImageIO.read(getClass().getResourceAsStream("/toad/tl01/toadI15.png"));
			tl01T8= ImageIO.read(getClass().getResourceAsStream("/toad/tl01/toadI16.png"));
			tl01T9= ImageIO.read(getClass().getResourceAsStream("/toad/tl01/toadI17.png"));
			tl01T10= ImageIO.read(getClass().getResourceAsStream("/toad/tl01/toadI18.png"));
			tl01T11= ImageIO.read(getClass().getResourceAsStream("/toad/tl01/toadI19.png"));
			tl01T12= ImageIO.read(getClass().getResourceAsStream("/toad/tl01/toadI20.png"));
			tl01T13= ImageIO.read(getClass().getResourceAsStream("/toad/tl01/toadI21.png"));
			tl01T14= ImageIO.read(getClass().getResourceAsStream("/toad/tl01/toadI22.png"));
			tl01T15= ImageIO.read(getClass().getResourceAsStream("/toad/tl01/toadI23.png"));
			
			tm01T1= ImageIO.read(getClass().getResourceAsStream("/toad/tm01/toadI24.png"));
			tm01T2= ImageIO.read(getClass().getResourceAsStream("/toad/tm01/toadI25.png"));
			tm01T3= ImageIO.read(getClass().getResourceAsStream("/toad/tm01/toadI26.png"));
			tm01T4= ImageIO.read(getClass().getResourceAsStream("/toad/tm01/toadI27.png"));
			tm01T5= ImageIO.read(getClass().getResourceAsStream("/toad/tm01/toadI28.png"));
			tm01T6= ImageIO.read(getClass().getResourceAsStream("/toad/tm01/toadI29.png"));
			tm01T7= ImageIO.read(getClass().getResourceAsStream("/toad/tm01/toadI30.png"));
			tm01T8= ImageIO.read(getClass().getResourceAsStream("/toad/tm01/toadI31.png"));
			tm01T9= ImageIO.read(getClass().getResourceAsStream("/toad/tm01/toadI32.png"));
			tm01T10= ImageIO.read(getClass().getResourceAsStream("/toad/tm01/toadI33.png"));
			tm01T11= ImageIO.read(getClass().getResourceAsStream("/toad/tm01/toadI34.png"));
			tm01T12= ImageIO.read(getClass().getResourceAsStream("/toad/tm01/toadI35.png"));
			tm01T13= ImageIO.read(getClass().getResourceAsStream("/toad/tm01/toadI36.png"));
			tm01T14= ImageIO.read(getClass().getResourceAsStream("/toad/tm01/toadI37.png"));
			tm01T15= ImageIO.read(getClass().getResourceAsStream("/toad/tm01/toadI38.png"));
			tm01T16= ImageIO.read(getClass().getResourceAsStream("/toad/tm01/toadI39.png"));
			
			tr01T1= ImageIO.read(getClass().getResourceAsStream("/toad/tr01/toadI40.png"));
			tr01T2= ImageIO.read(getClass().getResourceAsStream("/toad/tr01/toadI41.png"));
			tr01T3= ImageIO.read(getClass().getResourceAsStream("/toad/tr01/toadI42.png"));
			tr01T4= ImageIO.read(getClass().getResourceAsStream("/toad/tr01/toadI43.png"));
			tr01T5= ImageIO.read(getClass().getResourceAsStream("/toad/tr01/toadI44.png"));
			tr01T6= ImageIO.read(getClass().getResourceAsStream("/toad/tr01/toadI45.png"));
			tr01T7= ImageIO.read(getClass().getResourceAsStream("/toad/tr01/toadI46.png"));
			tr01T8= ImageIO.read(getClass().getResourceAsStream("/toad/tr01/toadI47.png"));
			tr01T9= ImageIO.read(getClass().getResourceAsStream("/toad/tr01/toadI48.png"));
			tr01T10= ImageIO.read(getClass().getResourceAsStream("/toad/tr01/toadI49.png"));
			tr01T11= ImageIO.read(getClass().getResourceAsStream("/toad/tr01/toadI50.png"));
			tr01T12= ImageIO.read(getClass().getResourceAsStream("/toad/tr01/toadI51.png"));
			tr01T13= ImageIO.read(getClass().getResourceAsStream("/toad/tr01/toadI52.png"));
			tr01T14= ImageIO.read(getClass().getResourceAsStream("/toad/tr01/toadI53.png"));
			tr01T15= ImageIO.read(getClass().getResourceAsStream("/toad/tr01/toadI54.png"));
			tr01T16= ImageIO.read(getClass().getResourceAsStream("/toad/tr01/toadI55.png"));
			
			td5T1= ImageIO.read(getClass().getResourceAsStream("/td5/toader9.png"));
			td5T2= ImageIO.read(getClass().getResourceAsStream("/td5/toader10.png"));
			td5T3= ImageIO.read(getClass().getResourceAsStream("/td5/toader11.png"));
			td5T4= ImageIO.read(getClass().getResourceAsStream("/td5/toader12.png"));
			td5T5= ImageIO.read(getClass().getResourceAsStream("/td5/toader13.png"));
			td5T6= ImageIO.read(getClass().getResourceAsStream("/td5/toader14.png"));
			td5T7= ImageIO.read(getClass().getResourceAsStream("/td5/toader15.png"));
			td5T8= ImageIO.read(getClass().getResourceAsStream("/td5/toader16.png"));
			td5T9= ImageIO.read(getClass().getResourceAsStream("/td5/toader17.png"));
			td5T10= ImageIO.read(getClass().getResourceAsStream("/td5/toader18.png"));
			td5T11= ImageIO.read(getClass().getResourceAsStream("/td5/toader19.png"));
			td5T12= ImageIO.read(getClass().getResourceAsStream("/td5/toader20.png"));
			td5T13= ImageIO.read(getClass().getResourceAsStream("/td5/toader21.png"));
			td5T14= ImageIO.read(getClass().getResourceAsStream("/td5/toader22.png"));
			td5T15= ImageIO.read(getClass().getResourceAsStream("/td5/toader23.png"));
			td5T16= ImageIO.read(getClass().getResourceAsStream("/td5/toader24.png"));
			
			ts5T1= ImageIO.read(getClass().getResourceAsStream("/ts5/toader25.png"));
			ts5T2= ImageIO.read(getClass().getResourceAsStream("/ts5/toader26.png"));
			ts5T3= ImageIO.read(getClass().getResourceAsStream("/ts5/toader27.png"));
			ts5T4= ImageIO.read(getClass().getResourceAsStream("/ts5/toader28.png"));
			ts5T5= ImageIO.read(getClass().getResourceAsStream("/ts5/toader29.png"));
			ts5T6= ImageIO.read(getClass().getResourceAsStream("/ts5/toader30.png"));
			ts5T7= ImageIO.read(getClass().getResourceAsStream("/ts5/toader31.png"));
			ts5T8= ImageIO.read(getClass().getResourceAsStream("/ts5/toader32.png"));
			ts5T9= ImageIO.read(getClass().getResourceAsStream("/ts5/toader33.png"));
			ts5T10= ImageIO.read(getClass().getResourceAsStream("/ts5/toader34.png"));
			ts5T11= ImageIO.read(getClass().getResourceAsStream("/ts5/toader35.png"));
			ts5T12= ImageIO.read(getClass().getResourceAsStream("/ts5/toader36.png"));
			ts5T13= ImageIO.read(getClass().getResourceAsStream("/ts5/toader37.png"));
			ts5T14= ImageIO.read(getClass().getResourceAsStream("/ts5/toader38.png"));
			ts5T15= ImageIO.read(getClass().getResourceAsStream("/ts5/toader39.png"));
			ts5T16= ImageIO.read(getClass().getResourceAsStream("/ts5/toader40.png"));
			
			tu5T1= ImageIO.read(getClass().getResourceAsStream("/tu5/toader41.png"));
			tu5T2= ImageIO.read(getClass().getResourceAsStream("/tu5/toader42.png"));
			tu5T3= ImageIO.read(getClass().getResourceAsStream("/tu5/toader43.png"));
			tu5T4= ImageIO.read(getClass().getResourceAsStream("/tu5/toader44.png"));
			tu5T5= ImageIO.read(getClass().getResourceAsStream("/tu5/toader45.png"));
			tu5T6= ImageIO.read(getClass().getResourceAsStream("/tu5/toader46.png"));
			tu5T7= ImageIO.read(getClass().getResourceAsStream("/tu5/toader47.png"));
			tu5T8= ImageIO.read(getClass().getResourceAsStream("/tu5/toader48.png"));
			tu5T9= ImageIO.read(getClass().getResourceAsStream("/tu5/toader49.png"));
			tu5T10= ImageIO.read(getClass().getResourceAsStream("/tu5/toader50.png"));
			tu5T11= ImageIO.read(getClass().getResourceAsStream("/tu5/toader51.png"));
			tu5T12= ImageIO.read(getClass().getResourceAsStream("/tu5/toader52.png"));
			tu5T13= ImageIO.read(getClass().getResourceAsStream("/tu5/toader53.png"));
			tu5T14= ImageIO.read(getClass().getResourceAsStream("/tu5/toader54.png"));
			tu5T15= ImageIO.read(getClass().getResourceAsStream("/tu5/toader55.png"));
			tu5T16= ImageIO.read(getClass().getResourceAsStream("/tu5/toader56.png"));
			
			ass1= ImageIO.read(getClass().getResourceAsStream("/idles3n4/ass1.png"));
			ass2= ImageIO.read(getClass().getResourceAsStream("/idles3n4/ass2.png"));
			ass3= ImageIO.read(getClass().getResourceAsStream("/idles3n4/ass3.png"));
			ass4= ImageIO.read(getClass().getResourceAsStream("/idles3n4/ass4.png"));
			ass5= ImageIO.read(getClass().getResourceAsStream("/idles3n4/ass5.png"));
			ass6= ImageIO.read(getClass().getResourceAsStream("/idles3n4/ass6.png"));
			ass7= ImageIO.read(getClass().getResourceAsStream("/idles3n4/ass7.png"));
			ass8= ImageIO.read(getClass().getResourceAsStream("/idles3n4/ass8.png"));
			
			tl34T1= ImageIO.read(getClass().getResourceAsStream("/tl34/toadI9.png"));
			tl34T2= ImageIO.read(getClass().getResourceAsStream("/tl34/toadI10.png"));
			tl34T3= ImageIO.read(getClass().getResourceAsStream("/tl34/toadI11.png"));
			tl34T4= ImageIO.read(getClass().getResourceAsStream("/tl34/toadI12.png"));
			tl34T5= ImageIO.read(getClass().getResourceAsStream("/tl34/toadI13.png"));
			tl34T6= ImageIO.read(getClass().getResourceAsStream("/tl34/toadI14.png"));
			tl34T7= ImageIO.read(getClass().getResourceAsStream("/tl34/toadI15.png"));
			tl34T8= ImageIO.read(getClass().getResourceAsStream("/tl34/toadI16.png"));
			tl34T9= ImageIO.read(getClass().getResourceAsStream("/tl34/toadI17.png"));
			tl34T10= ImageIO.read(getClass().getResourceAsStream("/tl34/toadI18.png"));
			tl34T11= ImageIO.read(getClass().getResourceAsStream("/tl34/toadI19.png"));
			tl34T12= ImageIO.read(getClass().getResourceAsStream("/tl34/toadI20.png"));
			tl34T13= ImageIO.read(getClass().getResourceAsStream("/tl34/toadI21.png"));
			tl34T14= ImageIO.read(getClass().getResourceAsStream("/tl34/toadI22.png"));
			tl34T15= ImageIO.read(getClass().getResourceAsStream("/tl34/toadI23.png"));
			
			tm34T1= ImageIO.read(getClass().getResourceAsStream("/tm34/tm34T1.png"));
			tm34T2= ImageIO.read(getClass().getResourceAsStream("/tm34/tm34T2.png"));
			tm34T3= ImageIO.read(getClass().getResourceAsStream("/tm34/tm34T3.png"));
			tm34T4= ImageIO.read(getClass().getResourceAsStream("/tm34/tm34T4.png"));
			tm34T5= ImageIO.read(getClass().getResourceAsStream("/tm34/tm34T5.png"));
			tm34T6= ImageIO.read(getClass().getResourceAsStream("/tm34/tm34T6.png"));
			tm34T7= ImageIO.read(getClass().getResourceAsStream("/tm34/tm34T7.png"));
			tm34T8= ImageIO.read(getClass().getResourceAsStream("/tm34/tm34T8.png"));
			tm34T9= ImageIO.read(getClass().getResourceAsStream("/tm34/tm34T9.png"));
			tm34T10= ImageIO.read(getClass().getResourceAsStream("/tm34/tm34T10.png"));
			tm34T11= ImageIO.read(getClass().getResourceAsStream("/tm34/tm34T11.png"));
			tm34T12= ImageIO.read(getClass().getResourceAsStream("/tm34/tm34T12.png"));
			tm34T13= ImageIO.read(getClass().getResourceAsStream("/tm34/tm34T13.png"));
			tm34T14= ImageIO.read(getClass().getResourceAsStream("/tm34/tm34T14.png"));
			tm34T15= ImageIO.read(getClass().getResourceAsStream("/tm34/tm34T15.png"));
			tm34T16= ImageIO.read(getClass().getResourceAsStream("/tm34/tm34T16.png"));
			
			tr34T1= ImageIO.read(getClass().getResourceAsStream("/tr34/tr34T1.png"));
			tr34T2= ImageIO.read(getClass().getResourceAsStream("/tr34/tr34T2.png"));
			tr34T3= ImageIO.read(getClass().getResourceAsStream("/tr34/tr34T3.png"));
			tr34T4= ImageIO.read(getClass().getResourceAsStream("/tr34/tr34T4.png"));
			tr34T5= ImageIO.read(getClass().getResourceAsStream("/tr34/tr34T5.png"));
			tr34T6= ImageIO.read(getClass().getResourceAsStream("/tr34/tr34T6.png"));
			tr34T7= ImageIO.read(getClass().getResourceAsStream("/tr34/tr34T7.png"));
			tr34T8= ImageIO.read(getClass().getResourceAsStream("/tr34/tr34T8.png"));
			tr34T9= ImageIO.read(getClass().getResourceAsStream("/tr34/tr34T9.png"));
			tr34T10= ImageIO.read(getClass().getResourceAsStream("/tr34/tr34T10.png"));
			tr34T11= ImageIO.read(getClass().getResourceAsStream("/tr34/tr34T11.png"));
			tr34T12= ImageIO.read(getClass().getResourceAsStream("/tr34/tr34T12.png"));
			tr34T13= ImageIO.read(getClass().getResourceAsStream("/tr34/tr34T13.png"));
			tr34T14= ImageIO.read(getClass().getResourceAsStream("/tr34/tr34T14.png"));
			tr34T15= ImageIO.read(getClass().getResourceAsStream("/tr34/tr34T15.png"));
			tr34T16= ImageIO.read(getClass().getResourceAsStream("/tr34/tr34T16.png"));
			
			warning1= ImageIO.read(getClass().getResourceAsStream("/warning/warning1.png"));
			warning2= ImageIO.read(getClass().getResourceAsStream("/warning/warning2.png"));
			warning3= ImageIO.read(getClass().getResourceAsStream("/warning/warning3.png"));
			warning4= ImageIO.read(getClass().getResourceAsStream("/warning/warning4.png"));
			warning5= ImageIO.read(getClass().getResourceAsStream("/warning/warning5.png"));
			warning6= ImageIO.read(getClass().getResourceAsStream("/warning/warning6.png"));
			warning7= ImageIO.read(getClass().getResourceAsStream("/warning/warning7.png"));
			warning8= ImageIO.read(getClass().getResourceAsStream("/warning/warning8.png"));
			
			
			
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	

	public void selectTarget() {
		int rand1 = (int) (Math.random() * 6);
		
		if (rand1 == 0) {
			targetList[0] = lilies.get(0);
			targetList[1] = lilies.get(3);
			targetList[2] = lilies.get(1);
			x = targetList[0].getX();
			y = targetList[0].getY();
			location = rand1;
		}
		if (rand1 == 1) {
			targetList[0] = lilies.get(1);
			targetList[1] = lilies.get(4);
			targetList[2] = lilies.get(2);
			x = targetList[0].getX();
			y = targetList[0].getY();
			location = rand1;
		}
		if (rand1 == 2) {
			targetList[0] = lilies.get(2);
			targetList[1] = lilies.get(4);
			targetList[2] = lilies.get(7);
			x = targetList[0].getX();
			y = targetList[0].getY();
			location = rand1;
		}
		if (rand1 == 3) {
			targetList[0] = lilies.get(7);
			targetList[1] = lilies.get(4);
			targetList[2] = lilies.get(6);
			x = targetList[0].getX();
			y = targetList[0].getY();
			location = rand1;
		}
		if (rand1 == 4) {
			targetList[0] = lilies.get(6);
			targetList[1] = lilies.get(3);
			targetList[2] = lilies.get(5);
			x = targetList[0].getX();
			y = targetList[0].getY();
			location = rand1;
		}
		if (rand1 == 5) {
			targetList[0] = lilies.get(5);
			targetList[1] = lilies.get(3);
			targetList[2] = lilies.get(0);
			x = targetList[0].getX();
			y = targetList[0].getY();
			location = rand1;
		}

	}

	public void reset() {
		active = false;
		warning = false;
		cooldown = 5 * 60;
		warningCount = 0;
		countdown = 0;
		targetList[0] = null;
		targetList[1] = null;
		targetList[2] = null;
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
				targetList[0] = null;
				targetList[1] = null;
				targetList[2] = null;
			}
		}
		if (active) {
			if (countdown > 120) {
				if (targetList[0] != null) {
					if(targetList[0].getJumped()&&gp.itemEquipped==4&&gp.batts>0) {
						active=false;
						countdown=0;
						cooldown = (int) (Math.random() * (5 * 60)) + (3 * 60);
						gp.batts--;
					}
					else if (targetList[0].getJumped()&&countdown<170) {

						gp.gameState = gp.gameOverState;
					}
					x = targetList[0].getX();
					y = targetList[0].getY();

				}
			} else if (countdown > 60) {
				if (targetList[1] != null) {
					if(targetList[1].getJumped()&&gp.itemEquipped==4&&gp.batts>0) {
						active=false;
						countdown=0;
						cooldown = (int) (Math.random() * (5 * 60)) + (3 * 60);
						gp.batts--;
					}
					else if (targetList[1].getJumped()&&countdown<70) {

						gp.gameState = gp.gameOverState;
					}
					
				}
			} else if (countdown > 0) {
				if (targetList[2] != null) {
					if(targetList[2].getJumped()&&gp.itemEquipped==4&&gp.batts>0&&countdown<10) {
						active=false;
						countdown=0;
						cooldown = (int) (Math.random() * (5 * 60)) + (3 * 60);
						gp.batts--;
					}
					else if (targetList[2].getJumped()&&countdown<10) {

						gp.gameState = gp.gameOverState;
					}
					
				}
			}
		}
		spriteCounter++;

		if (spriteCounter > 5) {
			if (spriteNum < 16) {
				spriteNum++;
			} else {
				spriteNum = 0;
			}
			spriteCounter = 0;
		}
		if (active&&countdown>120) {
			
			if (!pass1) {
				spriteNum=0;
			}
			pass1=true;
		}
		else if(active&&countdown>70) {
			if (!pass2) {
				spriteNum=0;
			}
			pass2=true;
		}
		else if(active&&countdown>0) {
			if (!pass3) {
				spriteNum=0;
			}
			pass3=true;
		}
		else if(!active) {
			pass1=false;
			pass2=false;
			pass3=false;
		}
	}

	public void draw(Graphics2D g2) {
		BufferedImage image = null;
		BufferedImage ass=null;
		BufferedImage objection=null;
		
		if (warning) {
			if (spriteNum%8 == 7) {
				objection = warning1;
			}
			if (spriteNum%8 == 6) {
				objection = warning2;
			}
			if (spriteNum%8 == 5) {
				objection = warning3;
			}
			if (spriteNum%8 == 4) {
				objection = warning4;
			}
			if (spriteNum%8 == 3) {
				objection = warning5;
			}
			if (spriteNum%8 == 2) {
				objection = warning6;
			}
			if (spriteNum%8 == 1) {
				objection = warning7;
			}
			if (spriteNum%8 == 0) {
				objection = warning8;
			}
			if (warningCount > 120) {
				if (targetList[0] != null) {
					
					
					g2.drawImage(objection, targetList[0].getX(), targetList[0].getY()-gp.screenHeight/24, gp.screenWidth/20, gp.screenHeight/12, null);
				}
			} else if (warningCount > 60) {
				if (targetList[1] != null) {
					
					g2.drawImage(objection, targetList[1].getX(), targetList[1].getY()-gp.screenHeight/24, gp.screenWidth/20, gp.screenHeight/12, null);
				}
			} else if (warningCount > 0) {
				if (targetList[2] != null) {
					
					g2.drawImage(objection, targetList[2].getX(), targetList[2].getY()-gp.screenHeight/24, gp.screenWidth/20, gp.screenHeight/12, null);
				}
			}
		}
		

		if (warning) {
			if (spriteNum%8 == 7) {
				image = idle1;
			}
			if (spriteNum%8 == 6) {
				image = idle2;
			}
			if (spriteNum%8 == 5) {
				image = idle3;
			}
			if (spriteNum%8 == 4) {
				image = idle4;
			}
			if (spriteNum%8 == 3) {
				image = idle5;
			}
			if (spriteNum%8 == 2) {
				image = idle6;
			}
			if (spriteNum%8 == 1) {
				image = idle7;
			}
			if (spriteNum%8 == 0) {
				image = idle8;
			}
			
			if(spriteNum%8==7) {
				ass=ass1;
			}
			if(spriteNum%8==6) {
				ass=ass2;
			}
			if(spriteNum%8==5) {
				ass=ass3;
			}
			if(spriteNum%8==4) {
				ass=ass4;
			}
			if(spriteNum%8==3) {
				ass=ass5;
			}
			if(spriteNum%8==2) {
				ass=ass6;
			}
			if(spriteNum%8==1) {
				ass=ass7;
			}
			if(spriteNum%8==0) {
				ass=ass8;
			}
			//u have to fine tune this for all locations btw lol xd, yo its future matthew, kys
			if(location==1||location==0) {
				g2.drawImage(image, targetList[0].getX()+gp.screenWidth/40, ((1)*gp.screenHeight/24), 5 * gp.screenWidth/20, 5 * gp.screenHeight/12, null);
			}
			if(location==2) {
				g2.drawImage(image, targetList[0].getX()-gp.screenWidth/40, (5)*gp.screenHeight/12-(gp.screenHeight/24), 5 * gp.screenWidth/20, 5 * gp.screenHeight/12, null);
			}
			if(location==5) {
				g2.drawImage(image, targetList[0].getX()-((3)*gp.screenWidth/20)-gp.screenWidth/40, (5)*gp.screenHeight/12-(gp.screenHeight/24), 5 * gp.screenWidth/20, 5 * gp.screenHeight/12, null);
			}
			if(location==3||location==4) {
				g2.drawImage(ass, targetList[2].getX()+2*gp.screenWidth/40, ((10/2)*gp.screenWidth/20), 5 * gp.screenWidth/20, 5 * gp.screenHeight/12, null);
			}

		}
		//tongue left for lcoations0n1
		if(active&&(location==0||location==1)&&(countdown>120)) {
			if (spriteNum%15 == 14) {
				image = tl01T1;
			}
			if (spriteNum%15 == 13) {
				image = tl01T2;
			}
			if (spriteNum%15 == 12) {
				image = tl01T3;
			}
			if (spriteNum%15 == 11) {
				image = tl01T4;
			}
			if (spriteNum%15 == 10) {
				image = tl01T5;
			}
			if (spriteNum%15 == 9) {
				image = tl01T6;
			}
			if (spriteNum%15 == 8) {
				image = tl01T7;
			}
			if (spriteNum%15 == 7) {
				image = tl01T8;
			}
			if (spriteNum%15 == 6) {
				image = tl01T9;
			}
			if (spriteNum%15 == 5) {
				image = tl01T10;
			}
			if (spriteNum%15 == 4) {
				image = tl01T11;
			}
			if (spriteNum%15 == 3) {
				image = tl01T12;
			}
			if (spriteNum%15 == 2) {
				image = tl01T13;
			}
			if (spriteNum%15 == 1) {
				image = tl01T14;
			}
			if (spriteNum%15 == 0) {
				image = tl01T15;
			}
			
			g2.drawImage(image, targetList[0].getX()+gp.screenWidth/40, (1)*gp.screenHeight/24, 5 * gp.screenWidth/20, 5 * gp.screenHeight/12, null);
		}
		else if(active&&(location==0||location==1)&&(countdown>70)) {
			if (spriteNum%16 == 15) {
				image = tm01T1;
			}
			if (spriteNum%16 == 14) {
				image = tm01T2;
			}
			if (spriteNum%16 == 13) {
				image = tm01T3;
			}
			if (spriteNum%16 == 12) {
				image = tm01T4;
			}
			if (spriteNum%16 == 11) {
				image = tm01T5;
			}
			if (spriteNum%16 == 10) {
				image = tm01T6;
			}
			if (spriteNum%16 == 9) {
				image = tm01T7;
			}
			if (spriteNum%16 == 8) {
				image = tm01T8;
			}
			if (spriteNum%16 == 7) {
				image = tm01T9;
			}
			if (spriteNum%16 == 6) {
				image = tm01T10;
			}
			if (spriteNum%16 == 5) {
				image = tm01T11;
			}
			if (spriteNum%16 == 4) {
				image = tm01T12;
			}
			if (spriteNum%16 == 3) {
				image = tm01T13;
			}
			if (spriteNum%16 == 2) {
				image = tm01T14;
			}
			if (spriteNum%16 == 1) {
				image = tm01T15;
			}
			if (spriteNum%16 == 0) {
				image = tm01T16;
			}
			
			g2.drawImage(image, targetList[0].getX()+gp.screenWidth/40, (1)*gp.screenHeight/24, 5 * gp.screenWidth/20, 5 * gp.screenHeight/12, null);
		}
		else if(active&&(location==0||location==1)&&(countdown>0)) {
			if (spriteNum%16 == 15) {
				image = tr01T1;
			}
			if (spriteNum%16 == 14) {
				image = tr01T2;
			}
			if (spriteNum%16 == 13) {
				image = tr01T3;
			}
			if (spriteNum%16 == 12) {
				image = tr01T4;
			}
			if (spriteNum%16 == 11) {
				image = tr01T5;
			}
			if (spriteNum%16 == 10) {
				image = tr01T6;
			}
			if (spriteNum%16 == 9) {
				image = tr01T7;
			}
			if (spriteNum%16 == 8) {
				image = tr01T8;
			}
			if (spriteNum%16 == 7) {
				image = tr01T9;
			}
			if (spriteNum%16 == 6) {
				image = tr01T10;
			}
			if (spriteNum%16 == 5) {
				image = tr01T11;
			}
			if (spriteNum%16 == 4) {
				image = tr01T12;
			}
			if (spriteNum%16 == 3) {
				image = tr01T13;
			}
			if (spriteNum%16 == 2) {
				image = tr01T14;
			}
			if (spriteNum%16 == 1) {
				image = tr01T15;
			}
			if (spriteNum%16 == 0) {
				image = tr01T16;
			}
			
			g2.drawImage(image, targetList[0].getX()+gp.screenWidth/40, (1)*gp.screenHeight/24, 5 * gp.screenWidth/20, 5 * gp.screenHeight/12, null);
		}
		//tongues of loc5
		if(active&&(location==5)&&(countdown>120)) {
			if (spriteNum%16 == 15) {
				image = td5T1;
			}
			if (spriteNum%16 == 14) {
				image = td5T2;
			}
			if (spriteNum%16 == 13) {
				image = td5T3;
			}
			if (spriteNum%16 == 12) {
				image = td5T4;
			}
			if (spriteNum%16 == 11) {
				image = td5T5;
			}
			if (spriteNum%16 == 10) {
				image = td5T6;
			}
			if (spriteNum%16 == 9) {
				image = td5T7;
			}
			if (spriteNum%16 == 8) {
				image = td5T8;
			}
			if (spriteNum%16 == 7) {
				image = td5T9;
			}
			if (spriteNum%16 == 6) {
				image = td5T10;
			}
			if (spriteNum%16 == 5) {
				image = td5T11;
			}
			if (spriteNum%16 == 4) {
				image = td5T12;
			}
			if (spriteNum%16 == 3) {
				image = td5T13;
			}
			if (spriteNum%16 == 2) {
				image = td5T14;
			}
			if (spriteNum%16 == 1) {
				image = td5T15;
			}
			if (spriteNum%16 == 0) {
				image = td5T16;
			}
			
			g2.drawImage(image, targetList[0].getX()-(2*gp.screenWidth/20), (3)*gp.screenHeight/12, 5 * gp.screenWidth/20, 5 * gp.screenHeight/12, null);
		
		}
		else if(active&&(location==5)&&(countdown>70)) {
			if (spriteNum%16 == 15) {
				image = ts5T1;
			}
			if (spriteNum%16 == 14) {
				image = ts5T2;
			}
			if (spriteNum%16 == 13) {
				image = ts5T3;
			}
			if (spriteNum%16 == 12) {
				image = ts5T4;
			}
			if (spriteNum%16 == 11) {
				image = ts5T5;
			}
			if (spriteNum%16 == 10) {
				image = ts5T6;
			}
			if (spriteNum%16 == 9) {
				image = ts5T7;
			}
			if (spriteNum%16 == 8) {
				image = ts5T8;
			}
			if (spriteNum%16 == 7) {
				image = ts5T9;
			}
			if (spriteNum%16 == 6) {
				image = ts5T10;
			}
			if (spriteNum%16 == 5) {
				image = ts5T11;
			}
			if (spriteNum%16 == 4) {
				image = ts5T12;
			}
			if (spriteNum%16 == 3) {
				image = ts5T13;
			}
			if (spriteNum%16 == 2) {
				image = ts5T14;
			}
			if (spriteNum%16 == 1) {
				image = ts5T15;
			}
			if (spriteNum%16 == 0) {
				image = ts5T16;
			}
			
			g2.drawImage(image, targetList[0].getX()-(2*gp.screenWidth/20), (3)*gp.screenHeight/12, 5 * gp.screenWidth/20, 5 * gp.screenHeight/12, null);
		
		}
		else if(active&&(location==5)&&(countdown>0)) {
			if (spriteNum%16 == 15) {
				image = tu5T1;
			}
			if (spriteNum%16 == 14) {
				image = tu5T2;
			}
			if (spriteNum%16 == 13) {
				image = tu5T3;
			}
			if (spriteNum%16 == 12) {
				image = tu5T4;
			}
			if (spriteNum%16 == 11) {
				image = tu5T5;
			}
			if (spriteNum%16 == 10) {
				image = tu5T6;
			}
			if (spriteNum%16 == 9) {
				image = tu5T7;
			}
			if (spriteNum%16 == 8) {
				image = tu5T8;
			}
			if (spriteNum%16 == 7) {
				image = tu5T9;
			}
			if (spriteNum%16 == 6) {
				image = tu5T10;
			}
			if (spriteNum%16 == 5) {
				image = tu5T11;
			}
			if (spriteNum%16 == 4) {
				image = tu5T12;
			}
			if (spriteNum%16 == 3) {
				image = tu5T13;
			}
			if (spriteNum%16 == 2) {
				image = tu5T14;
			}
			if (spriteNum%16 == 1) {
				image = tu5T15;
			}
			if (spriteNum%16 == 0) {
				image = tu5T16;
			}
			
			g2.drawImage(image, targetList[0].getX()-(2*gp.screenWidth/20), (3)*gp.screenHeight/12, 5 * gp.screenWidth/20, 5 * gp.screenHeight/12, null);
		
		}
		//loc2
		if(active&&(location==2)&&(countdown>120)) {
			if (spriteNum%16 == 15) {
				image = td5T1;
			}
			if (spriteNum%16 == 14) {
				image = td5T2;
			}
			if (spriteNum%16 == 13) {
				image = td5T3;
			}
			if (spriteNum%16 == 12) {
				image = td5T4;
			}
			if (spriteNum%16 == 11) {
				image = td5T5;
			}
			if (spriteNum%16 == 10) {
				image = td5T6;
			}
			if (spriteNum%16 == 9) {
				image = td5T7;
			}
			if (spriteNum%16 == 8) {
				image = td5T8;
			}
			if (spriteNum%16 == 7) {
				image = td5T9;
			}
			if (spriteNum%16 == 6) {
				image = td5T10;
			}
			if (spriteNum%16 == 5) {
				image = td5T11;
			}
			if (spriteNum%16 == 4) {
				image = td5T12;
			}
			if (spriteNum%16 == 3) {
				image = td5T13;
			}
			if (spriteNum%16 == 2) {
				image = td5T14;
			}
			if (spriteNum%16 == 1) {
				image = td5T15;
			}
			if (spriteNum%16 == 0) {
				image = td5T16;
			}
			
			g2.drawImage(image, (targetList[0].getX()+(gp.screenWidth/20))+((5/2)*gp.screenWidth/20), ((5)*gp.screenHeight/12)-((5/2)*gp.screenHeight/12), -5 * gp.screenWidth/20, 5 * gp.screenHeight/12, null);
		
		}
		else if(active&&(location==2)&&(countdown>70)) {
			if (spriteNum%16 == 15) {
				image = ts5T1;
			}
			if (spriteNum%16 == 14) {
				image = ts5T2;
			}
			if (spriteNum%16 == 13) {
				image = ts5T3;
			}
			if (spriteNum%16 == 12) {
				image = ts5T4;
			}
			if (spriteNum%16 == 11) {
				image = ts5T5;
			}
			if (spriteNum%16 == 10) {
				image = ts5T6;
			}
			if (spriteNum%16 == 9) {
				image = ts5T7;
			}
			if (spriteNum%16 == 8) {
				image = ts5T8;
			}
			if (spriteNum%16 == 7) {
				image = ts5T9;
			}
			if (spriteNum%16 == 6) {
				image = ts5T10;
			}
			if (spriteNum%16 == 5) {
				image = ts5T11;
			}
			if (spriteNum%16 == 4) {
				image = ts5T12;
			}
			if (spriteNum%16 == 3) {
				image = ts5T13;
			}
			if (spriteNum%16 == 2) {
				image = ts5T14;
			}
			if (spriteNum%16 == 1) {
				image = ts5T15;
			}
			if (spriteNum%16 == 0) {
				image = ts5T16;
			}
			
			g2.drawImage(image, (targetList[0].getX()+(gp.screenWidth/20))+((5/2)*gp.screenWidth/20), ((5)*gp.screenHeight/12)-((5/2)*gp.screenHeight/12), -5 * gp.screenWidth/20, 5 * gp.screenHeight/12, null);
		
		}
		else if(active&&(location==2)&&(countdown>0)) {
			if (spriteNum%16 == 15) {
				image = tu5T1;
			}
			if (spriteNum%16 == 14) {
				image = tu5T2;
			}
			if (spriteNum%16 == 13) {
				image = tu5T3;
			}
			if (spriteNum%16 == 12) {
				image = tu5T4;
			}
			if (spriteNum%16 == 11) {
				image = tu5T5;
			}
			if (spriteNum%16 == 10) {
				image = tu5T6;
			}
			if (spriteNum%16 == 9) {
				image = tu5T7;
			}
			if (spriteNum%16 == 8) {
				image = tu5T8;
			}
			if (spriteNum%16 == 7) {
				image = tu5T9;
			}
			if (spriteNum%16 == 6) {
				image = tu5T10;
			}
			if (spriteNum%16 == 5) {
				image = tu5T11;
			}
			if (spriteNum%16 == 4) {
				image = tu5T12;
			}
			if (spriteNum%16 == 3) {
				image = tu5T13;
			}
			if (spriteNum%16 == 2) {
				image = tu5T14;
			}
			if (spriteNum%16 == 1) {
				image = tu5T15;
			}
			if (spriteNum%16 == 0) {
				image = tu5T16;
			}
			
			g2.drawImage(image, (targetList[0].getX()+(gp.screenWidth/20))+((5/2)*gp.screenWidth/20), ((5)*gp.screenHeight/12)-((5/2)*gp.screenHeight/12), -5 * gp.screenWidth/20, 5 * gp.screenHeight/12, null);
		
		}
		//loc3
		if(active&&(location==3||location==4)&&(countdown>120)) {
			if (spriteNum%16 == 15) {
				image = tr34T1;
			}
			if (spriteNum%16 == 14) {
				image = tr34T2;
			}
			if (spriteNum%16 == 13) {
				image = tr34T3;
			}
			if (spriteNum%16 == 12) {
				image = tr34T4;
			}
			if (spriteNum%16 == 11) {
				image = tr34T5;
			}
			if (spriteNum%16 == 10) {
				image = tr34T6;
			}
			if (spriteNum%16 == 9) {
				image = tr34T7;
			}
			if (spriteNum%16 == 8) {
				image = tr34T8;
			}
			if (spriteNum%16 == 7) {
				image = tr34T9;
			}
			if (spriteNum%16 == 6) {
				image = tr34T10;
			}
			if (spriteNum%16 == 5) {
				image = tr34T11;
			}
			if (spriteNum%16 == 4) {
				image = tr34T12;
			}
			if (spriteNum%16 == 3) {
				image = tr34T13;
			}
			if (spriteNum%16 == 2) {
				image = tr34T14;
			}
			if (spriteNum%16 == 1) {
				image = tr34T15;
			}
			if (spriteNum%16 == 0) {
				image = tr34T16;
			}
			
			g2.drawImage(image, (targetList[2].getX())+2*gp.screenWidth/40, (targetList[1].getY()), 5 * gp.screenWidth/20, 5 * gp.screenHeight/12, null);
		
		}
		else if(active&&(location==3||location==4)&&(countdown>70)) {
			if (spriteNum%16 == 15) {
				image = tm34T1;
			}
			if (spriteNum%16 == 14) {
				image = tm34T2;
			}
			if (spriteNum%16 == 13) {
				image = tm34T3;
			}
			if (spriteNum%16 == 12) {
				image = tm34T4;
			}
			if (spriteNum%16 == 11) {
				image = tm34T5;
			}
			if (spriteNum%16 == 10) {
				image = tm34T6;
			}
			if (spriteNum%16 == 9) {
				image = tm34T7;
			}
			if (spriteNum%16 == 8) {
				image = tm34T8;
			}
			if (spriteNum%16 == 7) {
				image = tm34T9;
			}
			if (spriteNum%16 == 6) {
				image = tm34T10;
			}
			if (spriteNum%16 == 5) {
				image = tm34T11;
			}
			if (spriteNum%16 == 4) {
				image = tm34T12;
			}
			if (spriteNum%16 == 3) {
				image = tm34T13;
			}
			if (spriteNum%16 == 2) {
				image = tm34T14;
			}
			if (spriteNum%16 == 1) {
				image = tm34T15;
			}
			if (spriteNum%16 == 0) {
				image = tm34T16;
			}
			
			g2.drawImage(image, (targetList[2].getX())+2*gp.screenWidth/40, (targetList[1].getY()), 5 * gp.screenWidth/20, 5 * gp.screenHeight/12, null);
		
		}
		else if(active&&(location==3||location==4)&&(countdown>0)) {
			if (spriteNum%16 == 15) {
				image = tl34T1;
			}
			if (spriteNum%16 == 14) {
				image = tl34T2;
			}
			if (spriteNum%16 == 13) {
				image = tl34T3;
			}
			if (spriteNum%16 == 12) {
				image = tl34T4;
			}
			if (spriteNum%16 == 11) {
				image = tl34T5;
			}
			if (spriteNum%16 == 10) {
				image = tl34T6;
			}
			if (spriteNum%16 == 9) {
				image = tl34T7;
			}
			if (spriteNum%16 == 8) {
				image = tl34T8;
			}
			if (spriteNum%16 == 7) {
				image = tl34T9;
			}
			if (spriteNum%16 == 6) {
				image = tl34T10;
			}
			if (spriteNum%16 == 5) {
				image = tl34T11;
			}
			if (spriteNum%16 == 4) {
				image = tl34T12;
			}
			if (spriteNum%16 == 3) {
				image = tl34T13;
			}
			if (spriteNum%16 == 2) {
				image = tl34T14;
			}
			if (spriteNum%16 == 1) {
				image = tl34T15;
			}
			if (spriteNum%16 == 0) {
				image = tl34T15;
			}
			
			g2.drawImage(image, (targetList[2].getX())+2*gp.screenWidth/40, (targetList[1].getY()), 5 * gp.screenWidth/20, 5 * gp.screenHeight/12, null);
		
		}
		
		
	}

}
