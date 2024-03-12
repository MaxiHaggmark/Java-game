
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import java.util.List;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.util.Duration;

public class Location extends Canvas {
	private int width = 1400;
	private int height = 900;
	private Player player;
	private ArrayList<Powerup> powerUps;
	private long lastPUPSpawn;
	private boolean pUPSpawned = false;
	private HPUP heart;
	private Deagle deagle;
	private Grunt grunt;
	private long lastShot;
	private CollisionHandling cHandler;
	private Bullet bullet;
	private WaveHandler waveHandler;
	private boolean gameActive = true;
	List<Bullet> bulletsToRemove = new ArrayList<>();
	List<Enemy> enemiesToRemove = new ArrayList<>();
	private boolean isEnded = false;

	public Location(Player player, WaveHandler waveHandler) {
		this.player = player;
		this.waveHandler = waveHandler;
		cHandler = new CollisionHandling();
		setWidth(width);
		setHeight(height);
		heart = new HPUP();
		deagle = new Deagle();

	}

	public void move(KeyCode keyPressed) { // borde gå att skickas från main direkt till moveplayer

		if (player.isMovementKey(keyPressed)) {
			player.movePlayer(keyPressed);
			GraphicsContext gc = getGraphicsContext2D();
//waveOverlay();
		}
	}

	public void update() { // uppdatare i 60 fps, vi borde typ lägga all draw här o göra denhär klassen
							// till ett separat paket så fäljer vi kravspecce
		GraphicsContext gc = getGraphicsContext2D();

		// så vi kan pausa spelet
		if (gameActive) {
			gc.clearRect(0, 0, getWidth(), getHeight());
			drawGame();

			checkCollision();
			enemiesAndPowerups(System.currentTimeMillis(), gc);
			waveHandler.spawnFirstWave();
			endGame();
		}

	}

	public void drawGame() {
		GraphicsContext gc = getGraphicsContext2D();

		if (waveHandler.getWave() % 3 != 0) {
			gc.setFill(Color.DARKGOLDENROD);
			gc.fillRect(0, 0, width, height);

			gc.setLineWidth(75);
			gc.setStroke(Color.SADDLEBROWN);
			gc.strokeRect(0, 0, width, height);

			gc.setLineWidth(5);
			gc.setStroke(Color.BLACK);
			gc.strokeRect(35, 35, width - 70, height - 70);
		} else {
			gc.setFill(Color.CRIMSON);
			gc.fillRect(0, 0, width, height);

			gc.setLineWidth(75);
			gc.setStroke(Color.SADDLEBROWN);
			gc.strokeRect(0, 0, width, height);

			gc.setLineWidth(5);
			gc.setStroke(Color.BLACK);
			gc.strokeRect(35, 35, width - 70, height - 70);
		}

		player.drawYourself(gc);
		player.heartBar(gc);
		player.scoreBar(waveHandler, gc);
		player.getGun().updateBullets();
		player.getGun().renderBullets(gc);
		for (Enemy enemies : waveHandler.enemies) {
//			if (currentTime - lastShot >= 1000) {
			Grunt.getGun().updateBullets();
			Grunt.getGun().renderBullets(gc);
			lastShot = System.currentTimeMillis();
//			}
		}

		for (Enemy enemies : waveHandler.enemies) {
			enemies.render(gc);
		}

		for (Enemy enemies : waveHandler.enemies) {
			if (enemies != null) {
				enemies.attack(player, player.getXLocation(), player.getYLocation());
			}
		}

	}

	public void showScores() {
		Scoreboard.loadScores(getGraphicsContext2D());
//		ArrayList<String> scores = Scoreboard.getScoreList();
//		GraphicsContext gc = this.getGraphicsContext2D();
//		gc.setFont(new Font(40));
//		gc.setFill(Color.BLACK);
//		double width = this.getWidth();
//		double height = this.getHeight();
//		gc.fillText("Scores: ", width * 0.5, height * 0.5);
//		for (String score : scores) {
//			gc.fillText(score, width, height - 10);
//		}

	}

	public void checkCollision() {
		if (cHandler.isColliding(player.getHitBox(), heart.getHitBox()) && !heart.isPickedUp()) {
			heart.getPower(player);
			heart.changeSprite(player);
			heart.setPickedUp(true);
		}
		if (cHandler.isColliding(player.getHitBox(), deagle.getHitBox()) && !deagle.isPickedUp()) {
			deagle.getPower(player);
			deagle.changeSprite(player);
			deagle.setPickedUp(true);
		}

		// Fungerar som det ska nu, dem dör när dem blivit träffade två gånger
		for (Bullet bullet : player.getGun().getBullets()) {
			for (Enemy enemies : waveHandler.enemies) {
				if (cHandler.isColliding(enemies.getHitBox(), bullet.getHitBox())) {
					// lägger till de bullets o enemies som ska bort i en lista som rensas hela
					// tiden
					System.out.println("Träff");
					bulletsToRemove.add(bullet);
					enemies.setHealth(enemies.getHealth() - player.getDamage());
					if (enemies.getHealth() <= 0) {
						waveHandler.setScore(waveHandler.getScore() + 1);
						enemiesToRemove.add(enemies);
						waveHandler.setEnemiesKilled(waveHandler.getEnemiesKilled() + 1);
					}
				}
			}
		}
		// Enemy bullet-player
		for (Enemy enemy : waveHandler.enemies) {
			for (Bullet bullet : Grunt.getGun().getBullets()) {
				if (cHandler.isColliding(bullet.getHitBox(), player.getHitBox()) && !bullet.isHit()) {
					bulletsToRemove.add(bullet);
					player.setHealth(player.getHealth() - 1);
					bullet.setHit(true);
				}
			}
		}

		// enemy-player
//		for (Enemy enemies : waveHandler.enemies) {
//			if (cHandler.isColliding(enemies.getHitBox(), player.getHitBox())) {
//				enemiesToRemove.add(enemies);
//				System.out.println("Träff");
//			}
//		}

		// Sheriff-player
		for (Enemy sherrif : waveHandler.enemies) {
			if (sherrif instanceof Sheriff) {
				if (cHandler.isColliding(sherrif.getHitBox(), player.getHitBox())) {
					player.setHealth(player.getHealth() - 2);
				}
			}
		}

		// rensar listorna, den här delen ska funka
		player.getGun().getBullets().removeAll(bulletsToRemove);
		waveHandler.getEnemies().removeAll(enemiesToRemove);

	}

	public void enemiesAndPowerups(long currentTime, GraphicsContext gc) {
		if (heart != null && !heart.isPickedUp()) {
			heart.drawYourself(gc);
		}
		if (deagle != null && !deagle.isPickedUp()) {
			deagle.drawYourself(gc);
		}

		if (pUPSpawned && currentTime - lastPUPSpawn >= 15000) {
			pUPSpawned = false;
		}
		if (!pUPSpawned && currentTime - lastPUPSpawn >= 15000) {
			lastPUPSpawn = System.currentTimeMillis();
			pUPSpawned = true;
			heart = new HPUP();
			deagle = new Deagle();
			heart.spawnYourself(gc);
			deagle.spawnYourself(gc);
		}
	}

	public void waveOverlay(int Wave) {
		gameActive = false;
		GraphicsContext gc = this.getGraphicsContext2D();
		System.out.println("hej");
		gc.save();
		gc.setFont(new Font(48));
		gc.setFill(Color.RED);
		double width = this.getWidth();
		double height = this.getHeight();
		if (Wave < 100) {
			gc.fillText("Level " + Wave + " cleared!", width * 0.25, height * 0.5);

			new Timeline(new KeyFrame(Duration.seconds(2), e -> {
				gc.restore();
				gc.clearRect(0, 0, width, height);
				gameActive = true;
				drawGame();
			})).play();
		} else {
			gc.fillText("You died", width * 0.25, height * 0.5); // kommentaren under endGame()
		}
	}

	public void endGame() {
		if (isEnded) {
			return;
		}
		if (player.getHealth() <= 0) {
			if (waveHandler.getScore() > 0) {
				Scoreboard.saveScore(waveHandler.getScore());
			}
			showScores();
			waveOverlay(width); // fusk lösning ska fixas men fungerar ytligt
			isEnded = true;
		}
	}

//	private void addGrunt() {

	// Grunt grunt = new Grunt(10, 100, 1, Enemy.xSpawnPoints, Enemy.ySpawnPoints);
	// grunt.spawnYourself();
	// grunts.add(grunt);
	// }

}