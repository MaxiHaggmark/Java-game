import java.util.ArrayList;
import java.util.List;

public class WaveHandler {

	public List<Enemy> enemies;
	private int enemiesKilled;
	// de blev specifikt för grunts nu men vi får lösa fler enemies sen
	private int enemiesPerWave;
	private boolean firstWaveCleared = false;

//	private Player player;
	public WaveHandler(int enemiesPerWave) {
		this.enemies = new ArrayList<>();
		this.enemiesPerWave = enemiesPerWave;

	}

	public void spawnWave() {
		if (enemiesKilled == enemiesPerWave) {
			System.out.println(enemiesPerWave);
			System.out.println(enemiesKilled);
			enemiesPerWave += 2;
			for (int i = 1; i < enemiesPerWave; i++) {
				enemiesKilled = 0;
				Grunt grunt = new Grunt(1, 2, 1);
				grunt.spawnYourself();
				enemies.add(grunt);
				if (enemiesPerWave == 6) {
					Sheriff sheriff = new Sheriff(10, 100, 1);
					sheriff.spawnYourself();
					enemies.add(sheriff);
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

}
