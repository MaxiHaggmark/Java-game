
import java.util.ArrayList;

import java.util.List;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;

public class Location extends Canvas {
    private int width = 1400;
    private int height = 900;
    private Player player;
    private Grunt grunt;
 
private WaveHandler waveHandler;

    public Location(Player player, WaveHandler waveHandler) {
        this.player = player; 
        this.waveHandler = waveHandler;
        setWidth(width);
        setHeight(height);
    
    }

    public void move(KeyCode keyPressed) {    // borde gå att skickas från main direkt till moveplayer
    	
        
        if (player.isMovementKey(keyPressed)) {
            player.movePlayer(keyPressed);
            GraphicsContext gc = getGraphicsContext2D();
            
           
          waveHandler.spawnWave();
            
        }                       	          
    }
        
    public void update() {   // uppdatare i 60 fps, vi borde typ lägga all draw här o göra denhär klassen till ett separat paket så fäljer vi kravspecce
    	GraphicsContext gc = getGraphicsContext2D();
    	gc.clearRect(0, 0, getWidth(), getHeight());
    	
    	  drawGame(); 
    	        
      
    }

    

	public void drawGame() {
        GraphicsContext gc = getGraphicsContext2D();

        gc.setFill(Color.DARKGOLDENROD);
    	gc.fillRect(0, 0, width, height);
    	
    	gc.setLineWidth(75);
    	gc.setStroke(Color.SADDLEBROWN);
    	gc.strokeRect(0, 0, width, height);
    	
    	gc.setLineWidth(5);
        gc.setStroke(Color.BLACK);
        gc.strokeRect(35, 35, width - 70, height - 70);
        
        player.drawYourself(gc); 
    	player.getGun().updateBullets(); 
        player.getGun().renderBullets(gc);
        
        if (this.grunt != null) {
        	 grunt.getGun().updateBullets(); 
             grunt.getGun().renderBullets(gc);
             grunt.attack();
        } else {
            
        }
       
        
        for (Enemy enemies : waveHandler.enemies) {
            enemies.render(gc);
        }
        
    }
	
//	private void addGrunt() {
       
       // Grunt grunt = new Grunt(10, 100, 1, Enemy.xSpawnPoints, Enemy.ySpawnPoints);
       // grunt.spawnYourself();
     //   grunts.add(grunt);
   // }
  
    
    
}