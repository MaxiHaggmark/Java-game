import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;


public class Bullet extends Circle{

	   private static int bulletSize = 50;
	    private static Color bulletColor = Color.RED;

	    private int dirX;
	    private int dirY;
	
	public Bullet(int spawnX, int spawnY, int dirX, int dirY) {
		super(bulletSize, bulletColor);
		setTranslateX(spawnX);
        setTranslateY(spawnY);
        this.dirX = dirX;
        this.dirY = dirY;	
    	System.out.println("hej");
	}

	  public void update() {
	        setTranslateX(getTranslateX() + dirX);
	        setTranslateY(getTranslateY() + dirY);
	    }
	
}