package main;

import java.awt.Color;
import java.awt.Dimension;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.imageio.ImageIO;
import javax.swing.JPanel;

import buttons.Back2Menu;
import buttons.Buy;
import buttons.Clear;
import buttons.Close;
import buttons.FullscreenToggle;
import buttons.Go2Shop;
import buttons.PlayButton;
import buttons.Retry;
import data.SaveLoad;
import enemy.Bird;
import enemy.Gator;
import enemy.Toad;
import entity.Firefly;
import entity.Lilypad;
import entity.Player;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class GamePanel extends JPanel implements Runnable {

	// screen setting variables
	public final int tileSize = 48;
	final int maxScreenCol = 20;
	final int maxScreenRow = 12;
	public int screenWidth = tileSize * maxScreenCol;
	public int screenHeight = tileSize * maxScreenRow;

	int screenWidth2 = screenWidth;
	int screenHeight2 = screenHeight;
	BufferedImage tempScreen;
	Graphics2D g2;
	
	boolean fullscreen=false;
	public boolean gridVis=false;

	// that means 816*576
	int FPS = 60;
	public int gameState = 0;
	public final int titleState = 0;
	public final int playState = 1;
	public final int pauseState = 2;
	public final int gameOverState = 3;
	public final int shopState=4;
	private int scoreHelper = 60;
	private Integer score = 0;
	public Integer highScore = 0;
	public Integer fireFlies = 0;
	public Integer gloves=0;
	public Integer slings=0;
	public Integer tnts=0;
	public Integer batts=0;
	public int itemEquipped=0;

	Thread gameThread;
	KeyHandler keyH = new KeyHandler(this);
	private MouseHandler mouseH = new MouseHandler(this);
	public SaveLoad saveLoad = new SaveLoad(this);

	ArrayList<Lilypad> listOfLilies = new ArrayList<Lilypad>();
	Player p = new Player(this, keyH, listOfLilies);
	Gator gator = new Gator(this, listOfLilies, p);
	PlayButton playButton = new PlayButton(this, getMouseH());
	Retry r = new Retry(this, getMouseH());
	FullscreenToggle flscrn=new FullscreenToggle(this,getMouseH());
	private BufferedImage title, joever;
	Bird b = new Bird(this, p);
	int funFactor = 0;
	Toad t = new Toad(this, listOfLilies, p);
	Firefly f = new Firefly(this, listOfLilies, p);
	Clear clear = new Clear(this, getMouseH());
	Back2Menu menu=new Back2Menu(this,getMouseH());
	Close close=new Close(this,getMouseH());
	Go2Shop shop=new Go2Shop(this,getMouseH());
	Buy buy=new Buy(this,getMouseH());
	
	private BufferedImage crosshair,power0,power1,power2,power3,power4;
	

	public GamePanel() {
		this.setPreferredSize(new Dimension(screenWidth, screenHeight));
		this.setBackground(Color.getHSBColor(.56f, 1f, .29f));
		this.setDoubleBuffered(true);
		this.addKeyListener(keyH);
		this.addMouseListener(getMouseH());
		this.addMouseWheelListener(getMouseH());
		this.addMouseMotionListener(getMouseH());
		this.setFocusable(true);
		createLilyList();
		getAnImage();
		
	}

	public void getAnImage() {
		try {
			title = ImageIO.read(getClass().getResourceAsStream("/playButton/title.png"));
			joever = ImageIO.read(getClass().getResourceAsStream("/playButton/gameJoever.png"));
			crosshair = ImageIO.read(getClass().getResourceAsStream("/crosshair.png"));
			power0 = ImageIO.read(getClass().getResourceAsStream("/powerUps/power1.png"));
			power1 = ImageIO.read(getClass().getResourceAsStream("/powerUps/power2.png"));
			power2 = ImageIO.read(getClass().getResourceAsStream("/powerUps/power3.png"));
			power3 = ImageIO.read(getClass().getResourceAsStream("/powerUps/power4.png"));
			power4 = ImageIO.read(getClass().getResourceAsStream("/powerUps/power5.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void fullScreeningIt() {
		GraphicsEnvironment ge=GraphicsEnvironment.getLocalGraphicsEnvironment();
		GraphicsDevice gd=ge.getDefaultScreenDevice();
		gd.setFullScreenWindow(Main.window);
		
		fullscreen=true;
		
		screenWidth=Main.window.getWidth();
		screenHeight=Main.window.getHeight();
	
		
		;
		
		
		
	}
	
	public void noFullscreen() {
		GraphicsEnvironment ge=GraphicsEnvironment.getLocalGraphicsEnvironment();
		GraphicsDevice gd=ge.getDefaultScreenDevice();
		gd.setFullScreenWindow(null);
		
		Main.window.setSize(20*48, 12*48);
		screenWidth=Main.window.getWidth();
		screenHeight=Main.window.getHeight();
		Main.window.pack();
		fullscreen=false;
	}
	public boolean getFullscreen() {
		return fullscreen;
	}
	
	// LILYPAD NONSENSE

	public void createLilyList() {
		for (int repeat = 1; repeat < 9; repeat++) {
			if (repeat < 4) {
				Lilypad lilyR = new Lilypad(this, repeat * 11 * screenWidth/40, 2 * screenHeight/12, p);
				listOfLilies.add(lilyR);
			} else if (repeat < 6) {
				Lilypad lilyR = new Lilypad(this,(repeat * 12) * screenWidth/40-23*screenWidth/40, 5 * screenHeight/12, p);
				listOfLilies.add(lilyR);
			} else if (repeat < 9) {
				Lilypad lilyR = new Lilypad(this, ((repeat-5) * 11 ) * screenWidth/40, 8 * screenHeight/12, p);
				listOfLilies.add(lilyR);
			}
		}
	}

	public void updateLilies() {
		for (Lilypad L : listOfLilies) {
			L.update();
			for (int lol = 0; lol < listOfLilies.size() - 1; lol++) {
				if ((L.getSlot1() == listOfLilies.get(lol).getSlot1())
						&& (L.getSlot2() == listOfLilies.get(lol).getSlot2())) {
					if (L != listOfLilies.get(lol)) {
						listOfLilies.get(lol).generate();
					}
				}
			}
		}
		for (int repeat = 0; repeat < 8; repeat++) {
			if (repeat < 3) {
				
				listOfLilies.get(repeat).x=repeat * 11 * screenWidth/40+ 4 * screenWidth/20;
				listOfLilies.get(repeat).y=2 * screenHeight/12;
			} else if (repeat < 5) {
				listOfLilies.get(repeat).x=(repeat * 12) * screenWidth/40-23*screenWidth/40;
				listOfLilies.get(repeat).y=5 * screenHeight/12;
				
			} else if (repeat < 8) {
				
				listOfLilies.get(repeat).x=((repeat-5) * 11) * screenWidth/40+4 * screenWidth/20;
				listOfLilies.get(repeat).y=8 * screenHeight/12;
			}
		}
	}

	public void setupGame() {
		//tempScreen = new BufferedImage(screenWidth, screenHeight, BufferedImage.TYPE_INT_ARGB);
		//g2 = (Graphics2D)tempScreen.getGraphics();
		//fullScreeningIt();
		this.saveLoad.load();
		
	}
	// getting a game to run

	public void startGameThread() {
		gameThread = new Thread(this);
		gameThread.start();
	}

	@Override
	public void run() {
		// time
		double drawInterval = 1000000000 / FPS;
		double nextDrawTime = System.nanoTime() + drawInterval;

		

		while (gameThread != null) {
			update();
			repaint();
			//drawToTempScreen();
			//drawToScreen();
			
			try {
				double remainingTime = nextDrawTime - System.nanoTime();
				remainingTime = remainingTime / 1000000;
				if (remainingTime < 0) {
					remainingTime = 0;
				}
				Thread.sleep((long) remainingTime);
				nextDrawTime += drawInterval;
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

	public void reset() {
		p.setDefaults();
		gator.setDefaults();
		b.reset();
		t.reset();

		score = 0;
	}

	public void getHighScore() {
		if (score > highScore) {
			highScore = score;
		}

	}

	public void updateScore() {
		scoreHelper--;
		if (scoreHelper == 0) {
			score++;
			scoreHelper = 60;
		}
	}

	public void drawScore(Graphics2D g2) {
		funFactor += 5;

		g2.setColor(Color.white);
		g2.scale(2, 2);
		// g2.rotate(Math.toRadians(funFactor),tileSize,tileSize);
		g2.drawString("Score: " + score.toString(), tileSize / 2, tileSize);
		g2.drawString("Fireflies: " + fireFlies.toString(), tileSize / 2, tileSize * 2 / 3);

	}

	public void update() {
		
		if (gameState == playState) {
			this.setBackground(Color.getHSBColor(.56f, 1f, .29f));
			p.update();
			updateLilies();
			gator.update();
			b.update();
			updateScore();
			t.update();
			f.update();
		}
		if (gameState == titleState) {
			playButton.update();
			clear.update();
			close.update();
			flscrn.update();
			shop.update();
		}
		if (gameState == gameOverState) {
			this.setBackground(Color.black);
			getHighScore();
			menu.update();
			r.update();
		}
		if(gameState==pauseState) {
			menu.update();
		}
		if(gameState==shopState) {
			buy.update();
		}
		

	}



	public void drawGrid(Graphics2D g) {
		for (int c=0;c<20;c++) {
			g.drawLine(c*screenWidth/20, 0,c*screenWidth/20 , screenHeight);
		}
		for (int r=0;r<12;r++) {
			g.drawLine(0, r*screenHeight/12,screenWidth , r*screenHeight/12);
		}
		
	}
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2=(Graphics2D)g;

		Color myWhite = new Color(255, 255, 255);
		Color myRed = new Color(255, 0, 0);

		
		if (gameState == playState) {
			for (Lilypad l : listOfLilies) {
				l.draw(g2);
			}
			p.draw(g2);
			gator.draw(g2);
			b.draw(g2);
			t.draw(g2);
			f.draw(g2);
			
			
			if(itemEquipped==0) {
				g2.drawString("no equip", 19*screenWidth/40, 47*screenHeight/48);
				g2.drawImage(power0, 9*screenWidth/20,19*screenHeight/24,2*screenWidth/20,2*screenHeight/12,null);
				g2.drawImage(power4, 8*screenWidth/20,21*screenHeight/24,screenWidth/20,screenHeight/12,null);
				g2.drawImage(power1, 11*screenWidth/20,21*screenHeight/24,screenWidth/20,screenHeight/12,null);
			}
			if(itemEquipped==1) {
				g2.drawString("glove x"+gloves.toString(), 19*screenWidth/40, 47*screenHeight/48);
				
				g2.drawImage(power1, 9*screenWidth/20,19*screenHeight/24,2*screenWidth/20,2*screenHeight/12,null);
				g2.drawImage(power0, 8*screenWidth/20,21*screenHeight/24,screenWidth/20,screenHeight/12,null);
				g2.drawImage(power2, 11*screenWidth/20,21*screenHeight/24,screenWidth/20,screenHeight/12,null);
			}
			if(itemEquipped==2) {
				
				if(slings>0) {
					g2.drawImage(crosshair,getMouseH().getMouseX()-screenWidth/40,getMouseH().getMouseY()-screenHeight/24,screenWidth/20,screenHeight/12,null);
				}
				
				g2.drawString("sling x"+slings.toString(), 19*screenWidth/40, 47*screenHeight/48);
				
				
				g2.drawImage(power2, 9*screenWidth/20,19*screenHeight/24,2*screenWidth/20,2*screenHeight/12,null);
				g2.drawImage(power1, 8*screenWidth/20,21*screenHeight/24,screenWidth/20,screenHeight/12,null);
				g2.drawImage(power3, 11*screenWidth/20,21*screenHeight/24,screenWidth/20,screenHeight/12,null);
			}
			if(itemEquipped==3) {
				g2.drawString("tnt x"+tnts.toString(), 19*screenWidth/40, 47*screenHeight/48);
				
				
				g2.drawImage(power3, 9*screenWidth/20,19*screenHeight/24,2*screenWidth/20,2*screenHeight/12,null);
				g2.drawImage(power2, 8*screenWidth/20,21*screenHeight/24,screenWidth/20,screenHeight/12,null);
				g2.drawImage(power4, 11*screenWidth/20,21*screenHeight/24,screenWidth/20,screenHeight/12,null);
			}
			if(itemEquipped==4) {
				g2.drawString("batt x"+batts.toString(), 19*screenWidth/40, 47*screenHeight/48);
				
				
				g2.drawImage(power4, 9*screenWidth/20,19*screenHeight/24,2*screenWidth/20,2*screenHeight/12,null);
				g2.drawImage(power3, 8*screenWidth/20,21*screenHeight/24,screenWidth/20,screenHeight/12,null);
				g2.drawImage(power0, 11*screenWidth/20,21*screenHeight/24,screenWidth/20,screenHeight/12,null);
			}
			if (gridVis==true) {
				g2.setColor(myWhite);
				drawGrid(g2);
			}
			
			drawScore(g2);

		}

		if (gameState == pauseState) {
			menu.draw(g2);
			g2.scale(2, 2);
			g2.setColor(Color.white);
			g2.drawString("Score: " + score.toString(), tileSize * 4, tileSize * 2);
			
		}
		if (gameState == titleState) {
			this.setBackground(Color.getHSBColor(.56f, 1f, .29f));			
			BufferedImage image = title;
			g2.drawImage(image, (6*screenWidth)/20, (2*screenHeight)/12, (8*screenWidth)/20, (5*screenHeight)/12, null);
			playButton.draw(g2);
			clear.draw(g2);
			flscrn.draw(g2);
			close.draw(g2);
			shop.draw(g2);
			
		}
		if (gameState == gameOverState) {
			BufferedImage image = joever;
			g2.drawImage(image, 0, 0, screenWidth, screenHeight, null);
			menu.draw(g2);
			g2.scale(2, 2);
			g2.setColor(Color.white);
			g2.drawString("High Score: " + highScore.toString(), screenWidth/20 / 2, screenHeight/12 * 5);
			g2.drawString("Score: " + score.toString(), screenWidth/20 / 2, screenHeight/12 * (6) - screenHeight/24);
			g2.scale(.5,.5);
			r.draw(g2);
			
		}
		if(gameState==shopState) {
			g2.setColor(Color.white);
			buy.draw(g2);
			g2.drawString("shop", 10*screenWidth/20, 3*screenHeight/12);
			g2.drawString(gloves.toString(), 15*screenWidth/20, 4*screenHeight/12);
			g2.drawString(slings.toString(), 15*screenWidth/20, 5*screenHeight/12);
			g2.drawString(tnts.toString(), 15*screenWidth/20, 6*screenHeight/12);
			g2.drawString(batts.toString(), 15*screenWidth/20, 7*screenHeight/12);
			g2.drawString("gloves", 5*screenWidth/20, 4*screenHeight/12);
			g2.drawString("slings", 5*screenWidth/20, 5*screenHeight/12);
			g2.drawString("tnts", 5*screenWidth/20, 6*screenHeight/12);
			g2.drawString("batts",5*screenWidth/20, 7*screenHeight/12);
		}
		if (gridVis==true) {
			g2.setColor(myWhite);
			drawGrid(g2);
		}
		
		g2.dispose();
	}
	
	public void setState(int newGameState) {
		gameState=newGameState;
	}
	public int getState() {
		return gameState;
	}

	public MouseHandler getMouseH() {
		return mouseH;
	}

	public void setMouseH(MouseHandler mouseH) {
		this.mouseH = mouseH;
	}

}
