package graphics;
/**
 * Klass för grafiken bakom alla "entities" (spelaren, fienderna, bossen).
 * @author maxha735
 */
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import logic.Grunt;
import logic.Player;
import logic.Sheriff;

public class EntityRender {
	private Image spriteDefault;
	private Image spriteRight;
	private Image spriteLeft;
	private Image powerUpStatus;
	private Image powerUpStatusRight;
	private Image gruntSprite;
	private Image sheriffSprite;


	public EntityRender() {
		spriteDefault = new Image("Images/cowboyspriteplaceholder.png", 75, 100, false, false);
		spriteRight = new Image("Images/cowboyspriteplaceholder.png", 75, 100, false, false);
		spriteLeft = new Image("Images/cowboyspriteplaceholderleft.png", 75, 100, false, false);
		powerUpStatus = new Image("Images/cowboyspriteplaceholderpower.png", 75, 100, false, false);
		powerUpStatusRight = new Image("Images/cowboyspriteplaceholderpowerright.png", 75, 100, false, false);
		gruntSprite = new Image("Images/grunt.png", 75, 100, false, false);
		sheriffSprite = new Image("Images/sheriff.png", 150, 150, false, false);
		
	}
	public void drawPlayer(GraphicsContext gc, Player player) {
        Image spriteToUse = spriteDefault;
        KeyCode direction = player.getLastDirection();
        boolean isPoweredUp = player.isPoweredUp();

        if (isPoweredUp) {
            spriteToUse = direction == KeyCode.LEFT ? powerUpStatus : powerUpStatusRight;
        } else {
            if (direction == KeyCode.LEFT) {
                spriteToUse = spriteLeft;
            } else if (direction == KeyCode.RIGHT) {
                spriteToUse = spriteRight;
            }
        }

        gc.drawImage(spriteToUse, player.getXLocation(), player.getYLocation());
    }
	
	public void renderGrunt(GraphicsContext gc, Grunt grunt) {
		gc.drawImage(gruntSprite, grunt.getxLocation(), grunt.getyLocation());

	}
	
	public void renderSheriff(GraphicsContext gc, Sheriff sheriff) {
		gc.drawImage(sheriffSprite, sheriff.getxLocation(), sheriff.getyLocation());		

	}

	public void setSpriteDefault(Image spriteDefault) {
		this.spriteDefault = spriteDefault;
	}
	public Image getSpriteRight() {
		return spriteRight;
	}
	
	


}
