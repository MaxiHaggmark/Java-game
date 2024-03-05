import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;

public class Location extends Canvas {
    private int width = 1400;
    private int height = 900;
    private Player player;
  

    public Location(Player player) {
        this.player = player; 
        setWidth(width);
        setHeight(height);
        drawYourself(); 
        player.drawYourself(getGraphicsContext2D()); 
    }

    public void move(KeyCode keyPressed) {    // borde gå att skickas från main direkt till moveplayer
   
        
        if (player.isMovementKey(keyPressed)) {
            player.movePlayer(keyPressed);
        }
        
       

        
       	  
       
    
    }
    public void update() {   // uppdatare i 60 fps, vi borde typ lägga all draw här o göra denhär klassen till ett separat paket så fäljer vi kravspecce
    	GraphicsContext gc = getGraphicsContext2D();
    	//gc.clearRect(0, 0, getWidth(), getHeight());
    	  drawYourself(); 
    	  player.drawYourself(gc); 
    	player.getGun().updateBullets(); 
        player.getGun().renderBullets(gc);
      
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