import java.util.ArrayList;
import java.util.List;

public class WaveHandler {

	public List<Enemy> enemies;
	private int enemiesKilled;
	// de blev specifikt för grunts nu men vi får lösa fler enemies sen
	private int enemiesPerWave;
	private boolean firstWaveCleared = false;
	private int sheriffCounter = 1;
	private Location location;
	private int Wave = 1;
	private int score = 0;

	public WaveHandler(int enemiesPerWave) {
		this.enemies = new ArrayList<>();
		this.enemiesPerWave = enemiesPerWave;

	}

	public void spawnWave() {

		if (getEnemies().isEmpty()) {
			location.waveOverlay(Wave);
			Wave++;
			score = score + 5;
			enemiesPerWave += 1;

			for (int i = 1; i < enemiesPerWave; i++) {
				enemiesKilled = 0;
				Grunt grunt = new Grunt(1, 2, 1);
				grunt.spawnYourself();
				enemies.add(grunt);
				if (i % 3 == 0) {
					Sheriff sheriff = new Sheriff(1, 5, 1);
					sheriff.spawnYourself();
					enemies.add(sheriff);
					System.out.println(enemiesKilled);

				}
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

	public List<Enemy> getEnemies() {
		return enemies;
	}

	public int getEnemiesKilled() {
		return enemiesKilled;
	}

	public void setEnemiesKilled(int enemiesKilled) {
		this.enemiesKilled = enemiesKilled;
	}

	public void setLocation(Location location) {
		this.location = location;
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
	
	

}
