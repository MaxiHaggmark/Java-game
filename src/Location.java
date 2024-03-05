import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;

public class Location extends Canvas {
	private int width = 1400;
	private int height = 900;
	private Player player;
	private ArrayList<Powerup> powerUps;
	private long lastPUPSpawn;
	private boolean pUPSpawned = false;
	private HPUP heart;

	public Location(Player player) {
		this.player = player;
		setWidth(width);
		setHeight(height);
		drawYourself();
		heart = new HPUP();
	}

	public void move(KeyCode keyPressed) { // borde gå att skickas från main direkt till moveplayer

		if (player.isMovementKey(keyPressed)) {
			player.movePlayer(keyPressed);
		}

	}

	public void update(long currentTime) { // uppdatare i 60 fps, vi borde typ lägga all draw här o göra denhär klassen
		// till ett separat paket så fäljer vi kravspecce
		GraphicsContext gc = getGraphicsContext2D();
		drawYourself();
		player.drawYourself(gc);
		player.getGun().updateBullets();
		player.getGun().renderBullets(gc);
		
		if (heart != null) {
//			heart.checkBounds(player);
			heart.drawYourself(gc);
		}
		
		if (pUPSpawned && currentTime - lastPUPSpawn >= 1000) {
			pUPSpawned = false;
		}
		if (!pUPSpawned && currentTime - lastPUPSpawn >= 1000) {
			lastPUPSpawn = System.currentTimeMillis();
			pUPSpawned = true;
			heart = new HPUP();
			heart.spawnYourself(gc);
		}

	}

	public void drawYourself() {
		GraphicsContext gc = getGraphicsContext2D();

		gc.setFill(Color.DARKGOLDENROD);
		gc.fillRect(0, 0, width, height);

		gc.setLineWidth(75);
		gc.setStroke(Color.SADDLEBROWN);
		gc.strokeRect(0, 0, width, height);

		gc.setLineWidth(5);
		gc.setStroke(Color.BLACK);
		gc.strokeRect(35, 35, width - 70, height - 70);

	}
}