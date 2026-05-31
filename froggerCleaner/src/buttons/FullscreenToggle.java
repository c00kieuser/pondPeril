package buttons;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.Main;
import main.MouseHandler;



public class FullscreenToggle extends Button{
	private BufferedImage FSbutton;
	public FullscreenToggle(GamePanel gp, MouseHandler mouseH) {
		x=1*gp.screenWidth/20;
		y=10*gp.screenHeight/12;
		
		
		this.gp=gp;
		this.mouseH=mouseH;
		getImage();
		
	}
	public void getImage() {
		try {
			FSbutton=ImageIO.read(getClass().getResourceAsStream("/buttons/fullScreen.png"));
		} catch (IOException e) {
			
			e.printStackTrace();
		}
	}
	public void draw(Graphics2D g2) {
		
		
		g2.drawImage(FSbutton, x, y, (gp.screenWidth/20), (gp.screenHeight/12), null);
		g2.setColor(Color.white);
		//g2.scale(4, 4);
		//g2.drawString("fullscreen", x/4, (y/4) +(gp.screenHeight/48));
		//g2.scale(.25, .25);
	}
	
	public void update() {
		x = gp.screenWidth/40;
		y = 21 * gp.screenHeight/24;
		if (mouseH.isClicked() && mouseH.getMouseEvent() != null) {
			if (mouseH.getMouseEvent().getX() > x && mouseH.getMouseEvent().getX() < x + (gp.screenWidth/20)) {
				if (mouseH.getMouseEvent().getY() > y && mouseH.getMouseEvent().getY() < y + gp.screenHeight/12) {
					if (gp.getFullscreen()==false) {
						gp.reset();
						gp.fullScreeningIt();
						
						Main.window.dispose();
						Main.window.setUndecorated(true);
						Main.window.setVisible(true);
						Main.window.add(gp);
						gp.reset();
						gp.fullScreeningIt();
					}
					else {
						gp.reset();
						
						Main.window.dispose();
						Main.window.setUndecorated(false);
						Main.window.setVisible(true);
						Main.window.add(gp);
						
						gp.reset();
						gp.noFullscreen();
					}
					
				}

			}

		}
	}
	
}
