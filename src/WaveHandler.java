import java.util.ArrayList;
import java.util.List;

public class WaveHandler {
	
	 public List<Grunt> grunts;   // de blev specifikt för grunts nu men vi får lösa fler enemies sen
	private int gruntsPerWave;
	
	public WaveHandler(int gruntsPerWave) {
        this.grunts = new ArrayList<>();
        this.gruntsPerWave = gruntsPerWave;
     
    }
	
	 public void spawnWave() {
	        for (int i = 0; i < gruntsPerWave; i++) {
	            Grunt grunt = new Grunt(10, 100, 1, Enemy.xSpawnPoints, Enemy.ySpawnPoints);
	            grunt.spawnYourself();
	            grunts.add(grunt);
	        }
	 }
	    

	    public List<Grunt> getGrunts() {
	        return grunts;
	    }
}
