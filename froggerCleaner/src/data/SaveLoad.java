package data;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import main.GamePanel;

public class SaveLoad {
	
	GamePanel gp;
	
	public SaveLoad(GamePanel gp) {
		this.gp=gp;
	}
	public void save() {
		try {
		ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream(new File("save.dat")));
		
		DataStorage ds= new DataStorage();
		
		ds.highScore=gp.highScore;
		ds.fireFlies=gp.fireFlies;
		ds.gloves=gp.gloves;
		ds.slings=gp.slings;
		ds.tnts=gp.tnts;
		ds.batts=gp.batts;
		
		oos.writeObject(ds);
		
		}	
		catch(Exception e) {
			System.out.println("save exception");
		}
	}
	public void load() {
		try {
			ObjectInputStream ois = new ObjectInputStream(new FileInputStream(new File("save.dat")));
			
			DataStorage ds=(DataStorage)ois.readObject();
			
			gp.highScore=ds.highScore;
			gp.fireFlies=ds.fireFlies;
			gp.gloves=ds.gloves;
			gp.slings=ds.slings;
			gp.tnts=ds.tnts;
			gp.batts=ds.batts;
			
		}
		catch(Exception e){
			System.out.println("load exception");
		}
	}
	
	public void clear() {
		try {
			ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream(new File("save.dat")));
		
			DataStorage ds= new DataStorage();
			
			ds.highScore=0;
			ds.fireFlies=0;
			ds.gloves=0;
			ds.slings=0;
			ds.tnts=0;
			ds.batts=0;
			
			oos.writeObject(ds);
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			ObjectInputStream ois = new ObjectInputStream(new FileInputStream(new File("save.dat")));
			
			DataStorage ds=(DataStorage)ois.readObject();
			
			gp.highScore=0;
			gp.fireFlies=0;
			gp.gloves=0;
			gp.slings=0;
			gp.tnts=0;
			gp.batts=0;
			
		}
		catch(Exception e){
			System.out.println("load exception");
		}
		
		
	}
	
}
