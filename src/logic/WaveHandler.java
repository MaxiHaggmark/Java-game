package logic;

import java.util.ArrayList;
import java.util.List;

import graphics.GameRender;

public class WaveHandler {

	public List<Grunt> enemies;
	public List<Sheriff> sheriffs;
	private int enemiesKilled;
	private int enemiesPerWave;
	private boolean firstWaveCleared = false;
	private GameRender gRender;
	private int Wave = 1;
	private Game game;
	private int score = 0;
    private boolean overlayNeeded = false;

	public WaveHandler(int enemiesPerWave) {
		this.enemies = new ArrayList<>();
		this.sheriffs = new ArrayList<>();
		this.enemiesPerWave = enemiesPerWave;

	}

	public void spawnWave() {

		if (enemies.isEmpty() && sheriffs.isEmpty()) {
			overlayNeeded = true;
			Wave++;
			score = score + 5;
			enemiesPerWave += 1;

			if (Wave % 3 == 0) {
				Sheriff sheriff = new Sheriff(1, 5, 1);
				sheriff.spawnYourself();
				sheriffs.add(sheriff);
			}
			for (int i = 1; i < enemiesPerWave; i++) {
				enemiesKilled = 0;
				Grunt grunt = new Grunt(1, 2, 1);
				grunt.spawnYourself();
				enemies.add(grunt);
			}
		}
	}

	public void spawnFirstWave() {
		if (!firstWaveCleared) {
			for (int i = 0; i < 2; i++) {
				Grunt grunt = new Grunt(1, 2, 1);
				grunt.spawnYourself();
				enemies.add(grunt);
				firstWaveCleared = true;

			}
		} else {
			spawnWave();

		}
	}

	public List<Grunt> getEnemies() {
		return enemies;
	}
	
	public List<Sheriff> getSheriffs() {
		return sheriffs;
	}

	public int getEnemiesKilled() {
		return enemiesKilled;
	}

	public void setEnemiesKilled(int enemiesKilled) {
		this.enemiesKilled = enemiesKilled;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	public int getWave() {
		return Wave;
	}

	public void setGameRender(GameRender gRender) {
		this.gRender = gRender;
	}

	public void setGame(Game game) {
		this.game = game;
	}

	public boolean isOverlayNeeded() {
		return overlayNeeded;
	}

	public void setOverlayNeeded(boolean overlayNeeded) {
		this.overlayNeeded = overlayNeeded;
	}

}
