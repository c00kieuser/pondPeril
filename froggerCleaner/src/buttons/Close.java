package buttons;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.MouseHandler;

public class Close extends Button{
	private BufferedImage button;
	
	public Close(GamePanel gp, MouseHandler mouseH) {
		this.gp=gp;
		this.mouseH=mouseH;
		
		x = (7*gp.screenWidth)/40;
		y = (21 * gp.screenHeight)/24;
		try {
			button=ImageIO.read(getClass().getResourceAsStream("/buttons/exit.png"));
		} catch (IOException e) {
			
			e.printStackTrace();
		}
	}
	public void update() {
		x = (7*gp.screenWidth)/40;
		y = (21 * gp.screenHeight)/24;
		if (mouseH.isClicked() && mouseH.getMouseEvent() != null) {
			if (mouseH.getMouseEvent().getX() > x && mouseH.getMouseEvent().getX() < x + gp.screenWidth/20) {
				if (mouseH.getMouseEvent().getY() > y && mouseH.getMouseEvent().getY() < y + gp.screenHeight/12) {
					System.exit(0);
					
				}

			}

		}
	}
	public void draw(Graphics2D g2) {
		g2.drawImage(button, x, y, gp.screenWidth/20, gp.screenHeight/12, null);
		
		
	}

}
