package buttons;

import main.GamePanel;
import main.MouseHandler;

public class Button {
	public int x,y,spriteCounter,spriteNum;
	public int getX() {
		return x;
	}
	public void setX(int x) {
		this.x = x;
	}
	public int getY() {
		return y;
	}
	public void setY(int y) {
		this.y = y;
	}
	GamePanel gp;
	MouseHandler mouseH;
	
}
