/**
 * Klass som hanterar stor del av spelets logik, exempelvis uppdateringen av kollisioner och att spawna saker.
 * @author maxha735
 * @author vicfu062
 */
package logic;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class Game {
	private long lastPUPSpawn;
	private boolean pUPSpawned = false;
	public HPUP heart;
	private Player player;
	private WaveHandler waveHandler;
	public Deagle deagle;
	private CollisionHandling cHandler;
	private audioPlayer audioPlayer;
	private boolean gameActive = true;
	List<Bullet> bulletsToRemove = new ArrayList<>();
	List<Enemy> enemiesToRemove = new ArrayList<>();

	public Game(Player player, WaveHandler waveHandler) {
		cHandler = new CollisionHandling();
		this.player = player;
		this.waveHandler = waveHandler;
		this.gameActive = true;
		heart = new HPUP();
		deagle = new Deagle();
		try {
			audioPlayer = new audioPlayer("Sounds/hurt_c_08-102842.wav");
		} catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
			e.printStackTrace();
		}

	}

	public void update() { // uppdatare i 60 fps, vi borde typ lägga all draw här o göra denhär klassen
							// till ett separat paket så fäljer vi kravspecce
		if (!isGameActive()) {
			return;
		}
		// så vi kan pausa spelet
		checkCollision();
		enemiesAndPowerups(System.currentTimeMillis());
		waveHandler.spawnFirstWave();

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
			for (Grunt grunt : waveHandler.enemies) {
				if (cHandler.isColliding(grunt.getHitBox(), bullet.getHitBox())) {
					// lägger till de bullets o enemies som ska bort i en lista som rensas hela
					// tiden
					if (audioPlayer != null) {
						audioPlayer.play();
					}
					bulletsToRemove.add(bullet);
					grunt.setHealth(grunt.getHealth() - player.getDamage());
					if (grunt.getHealth() <= 0) {
						waveHandler.setScore(waveHandler.getScore() + 1);
						enemiesToRemove.add(grunt);
						waveHandler.setEnemiesKilled(waveHandler.getEnemiesKilled() + 1);
					}
				}
			}
		}

		for (Bullet bullet : player.getGun().getBullets()) {
			for (Sheriff sheriff : waveHandler.sheriffs) {
				if (cHandler.isColliding(sheriff.getHitBox(), bullet.getHitBox())) {
					if (audioPlayer != null) {
						audioPlayer.play();
					}
					bulletsToRemove.add(bullet);
					sheriff.setHealth(sheriff.getHealth() - player.getDamage());
					if (sheriff.getHealth() <= 0) {
						waveHandler.setScore(waveHandler.getScore() + 3);
						enemiesToRemove.add(sheriff);
						waveHandler.setEnemiesKilled(waveHandler.getEnemiesKilled() + 1);
					}
				}
			}
		}
		// Enemy bullet-player
		for (Grunt grunt : waveHandler.enemies) {
			for (Bullet bullet : Grunt.getGun().getBullets()) {
				if (cHandler.isColliding(bullet.getHitBox(), player.getHitBox()) && !bullet.isHit()) {
					if (audioPlayer != null) {
						audioPlayer.play();
					}
					bulletsToRemove.add(bullet);
					player.setHealth(player.getHealth() - grunt.getDamage());
					bullet.setHit(true);
				}
			}
		}

		// Sheriff-player
		for (Sheriff sherrif : waveHandler.sheriffs) {
			if (sherrif instanceof Sheriff) {
				long lastBump = 0L;
				if (((Sheriff) sherrif).isBumped() == true && System.currentTimeMillis() - lastBump >= 5000) {
					((Sheriff) sherrif).setBumped(false);
				}
				if (((Sheriff) sherrif).isBumped() == false && System.currentTimeMillis() - lastBump >= 5000) {
					lastBump = System.currentTimeMillis();
					((Sheriff) sherrif).setBumped(true);
				}
				if (cHandler.isColliding(sherrif.getHitBox(), player.getHitBox())
						&& ((Sheriff) sherrif).isBumped() == false) {
					player.setHealth(player.getHealth() - 2);
					((Sheriff) sherrif).setBumped(true);
				}
			}
		}

		// rensar listorna, den här delen ska funka
		player.getGun().getBullets().removeAll(bulletsToRemove);
		waveHandler.getEnemies().removeAll(enemiesToRemove);
		waveHandler.getSheriffs().removeAll(enemiesToRemove);

	}

	public void enemiesAndPowerups(long currentTime) {

		if (pUPSpawned && currentTime - lastPUPSpawn >= 15000) {
			pUPSpawned = false;
		}
		if (!pUPSpawned && currentTime - lastPUPSpawn >= 15000) {
			lastPUPSpawn = System.currentTimeMillis();
			pUPSpawned = true;
			heart = new HPUP();
			deagle = new Deagle();
			heart.spawnYourself();
			deagle.spawnYourself();
		}
	}

	public boolean isGameActive() {
		return gameActive;
	}

	public void setGameActive(boolean gameActive) {
		this.gameActive = gameActive;
	}

}