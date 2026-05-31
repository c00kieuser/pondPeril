package main;

import java.awt.MouseInfo;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;

import buttons.PlayButton;

public class MouseHandler implements MouseListener,MouseWheelListener,MouseMotionListener {

	GamePanel gp;
	private boolean clicked;
	MouseEvent l;
	int mouseX;
	int mouseY;
	
	public boolean isClicked() {
		return clicked;
	}

	

	public MouseHandler(GamePanel gp) {
		this.gp=gp;
		clicked=false;
		
	}
	public void setClicked(boolean crap) {
		clicked=crap;
	}
	
	@Override
	public void mouseClicked(MouseEvent e) {
//		l=e;
//		clicked=true;
//		
//		e.consume();
		
		
	}

	@Override
	public void mousePressed(MouseEvent e) {
		l=e;
		clicked=true;
		if(gp.itemEquipped==2&&gp.slings>0) {
			gp.slings--;
		}
		e.consume();
	}
	
	@Override
	public void mouseReleased(MouseEvent e) {
		
		l=e;
		clicked=false;
		e.consume();
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {

	}

	@Override
	public void mouseExited(MouseEvent e) {

	}
	public MouseEvent getMouseEvent() {
		return l;
	}
	public void setMouseEvent(MouseEvent uhm) {
		
	}


	
	@Override
	public void mouseWheelMoved(MouseWheelEvent e) {
		// TODO Auto-generated method stub
//		if(gp.itemEquipped<4) {
//			gp.itemEquipped+=1;
//		}
//		else {
//			gp.itemEquipped=0;
//		}
		int d=e.getWheelRotation();
		
		if(d<0) {
			
				if(gp.itemEquipped>0) {
					gp.itemEquipped--;
				}
				else {
					gp.itemEquipped=4;
				}
				
			
			
		}
		else if(d>0){
			
				if(gp.itemEquipped<4) {
					gp.itemEquipped++;
				}
				else {
					gp.itemEquipped=0;
				}
			}
			
		
		
	}



	@Override
	public void mouseDragged(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}


	
	public int getMouseX() {
		return mouseX;
	}

	public int getMouseY() {
		return mouseY;
	}


	
	
	@Override
	public void mouseMoved(MouseEvent e) {
		
		
		
			if(gp.fullscreen==false) {
				mouseX=(int)e.getXOnScreen()-gp.getLocationOnScreen().x;
				mouseY=(int)e.getYOnScreen()-gp.getLocationOnScreen().y;
			}
			else {
				mouseX=(int)e.getXOnScreen();
				mouseY=(int)e.getYOnScreen();
			}
			
		
		
		
		
	}
	
}