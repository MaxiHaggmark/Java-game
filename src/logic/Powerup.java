package logic;
import java.util.Timer;
import java.util.TimerTask;

import graphics.EntityRender;
import javafx.scene.image.Image;

public abstract class Powerup {
	private Image powerUpStatus;
	private Timer timer = new Timer("Timer");
	private EntityRender eRender;
	
	
	public Powerup() {
		powerUpStatus = new Image("Images/cowboyspriteplaceholderpower.png", 75, 100, false, false);
		
		
	}
	
	public void changeSprite(Player player) {
		eRender.setSpriteDefault(powerUpStatus);
		long delay = 10L;
	    TimerTask change = new TimerTask() {
	        public void run() {
	            eRender.setSpriteDefault(eRender.getSpriteRight());
	        }
	};
    timer.schedule(change, delay);
	}

	
	public abstract void spawnYourself();
	
}
