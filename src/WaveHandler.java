import java.util.ArrayList;
import java.util.List;

public class WaveHandler {
	
	 public List<Enemy> enemies;   // de blev specifikt för grunts nu men vi får lösa fler enemies sen
	private int enemiesPerWave;
	private Player player;
	public WaveHandler(int enemiesPerWave) {
        this.enemies = new ArrayList<>();
        this.enemiesPerWave = enemiesPerWave;
        
     
    }
	
	 public void spawnWave() {
	        for (int i = 0; i < enemiesPerWave; i++) {
	            Grunt grunt = new Grunt(10, 100, 1, Enemy.xSpawnPoints, Enemy.ySpawnPoints, player);
	            grunt.spawnYourself();
	            enemies.add(grunt);
	        }
	 }
	    

	    public List<Enemy> getEnemies() {
	        return enemies;
	    }
}
