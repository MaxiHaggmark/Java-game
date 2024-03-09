import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;


public class Bullet extends Circle{

	   private static int bulletSize = 10;
	    private static Color bulletColor = Color.BLACK;

	    private int dirX;
	    private int dirY;
	    
		private int tempLocationX;
		private int tempLocationY;
		
	
	public Bullet(int spawnX, int spawnY, int dirX, int dirY) {
		super(bulletSize, bulletColor);
		setTranslateX(spawnX);
        setTranslateY(spawnY);
        this.dirX = dirX;
        this.dirY = dirY;	
    	
	}

	  public void update() {
	        setTranslateX(getTranslateX() + dirX);
	        setTranslateY(getTranslateY() + dirY);
	    }
	  
	  public int getBulletSize(){
		  return bulletSize;
	  }
	  
		public Rectangle getHitBox() {   // fattar inte riktigt hur dehär funkar
			return new Rectangle(tempLocationX, tempLocationY, 5, 5);
		}
	
}