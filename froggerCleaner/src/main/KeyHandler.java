package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener{

	public boolean upPressed, downPressed, leftPressed, rightPressed;
	GamePanel gp;
	public KeyHandler(GamePanel gp) {
		this.gp=gp;
	}
	
	@Override
	public void keyTyped(KeyEvent e) {
	}
	@Override
	public void keyPressed(KeyEvent e) {
		Integer code=e.getKeyCode();
		if(code==KeyEvent.VK_W) {
			upPressed=true;
		}
		if(code==KeyEvent.VK_S) {
			downPressed=true;
		}
		if(code==KeyEvent.VK_A) {
			leftPressed=true;
		}
		if(code==KeyEvent.VK_D) {
			rightPressed=true;
		}
		if(code==KeyEvent.VK_ESCAPE) {
			if((gp.gameState==gp.playState)||(gp.gameState==gp.shopState)) {
				gp.gameState=gp.pauseState;
			}
			else if(gp.gameState==gp.pauseState) {
				gp.gameState=gp.playState;
			}
		}
		if(code==KeyEvent.VK_G) {
			if(gp.gridVis==false) {
				gp.gridVis=true;
			}
			else {
				gp.gridVis=false;
			}
		}
		if(code==KeyEvent.VK_B) {
			gp.setState(4);
			int rando=(int)(Math.random()*4);
			if(rando==0) {
				gp.batts++;
			}
			if(rando==1) {
				gp.gloves++;
			}
			if(rando==2) {
				gp.slings++;
			}
			if(rando==3) {
				gp.tnts++;
			}
		}
	}
	@Override
	public void keyReleased(KeyEvent e) {
		int code = e.getKeyCode();
		
		if(code==KeyEvent.VK_W) {
			upPressed=false;
			
		}
		if(code==KeyEvent.VK_S) {
			downPressed=false;
		}
		if(code==KeyEvent.VK_A) {
			leftPressed=false;
		}
		if(code==KeyEvent.VK_D) {
			rightPressed=false;
		}

	}
	
}
