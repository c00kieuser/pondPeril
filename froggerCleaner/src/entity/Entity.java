package entity;

import java.util.ArrayList;

import main.GamePanel;

public class Entity {
	public int x,y;
	public String slot1,slot2;
	GamePanel gp;
	ArrayList<Lilypad> lilies;
	
	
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

	public String getSlot1() {
		return slot1;
	}

	public void setSlot1(String slot1) {
		this.slot1 = slot1;
	}

	public String getSlot2() {
		return slot2;
	}

	public void setSlot2(String slot2) {
		this.slot2 = slot2;
	}
	public void resetCode() {

		slot1 = null;
		slot2 = null;
	}
	
	
}
