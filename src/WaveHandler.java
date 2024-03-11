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
	public WaveHandler(int enemiesPerWave) {
		this.enemies = new ArrayList<>();
		this.enemiesPerWave = enemiesPerWave;

	}

	public void spawnWave() {
		
	
		if (getEnemies().isEmpty()) {
			location.waveOverlay(Wave);
			Wave++;
	
			enemiesPerWave += 1;
			for (int i = 1; i < enemiesPerWave; i++) {
				enemiesKilled = 0;
				Grunt grunt = new Grunt(1, 2, 1);
				grunt.spawnYourself();
				enemies.add(grunt);
				//if (enemiesPerWave >= 2) {
				//	for (int x = 1; x < sheriffCounter; x++) {						
						Sheriff sheriff = new Sheriff(1, 1, 1);
						sheriff.spawnYourself();
						enemies.add(sheriff);
						//sheriffCounter = sheriffCounter + 1;
						System.out.println(enemiesKilled);
			//		}
				
			//	}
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
	 

}
