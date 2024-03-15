package graphics;
/**
 * Klass för grafiken bakom saker som spawnar på skärmen, powerups samt skotten.
 * @author maxha735
 * @author vicfu062
 */
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import logic.Bullet;
import logic.Deagle;
import logic.HPUP;
import logic.Weapon;

public class SpawnableRender {
	private Image deagleSprite;
	private Image heartSprite;

	public SpawnableRender() {
		deagleSprite = new Image("Images/deagle.png", 60, 35, false, false);
		heartSprite = new Image("Images/heart.png", 50, 50, false, false);
	}

	public void renderBullets(GraphicsContext gc, Weapon weapon) {

		for (Bullet bullet : weapon.getBullets()) {

			gc.setFill(bullet.getFill());
			gc.fillOval(bullet.getTranslateX(), bullet.getTranslateY(), bullet.getBulletSize(), bullet.getBulletSize());

		}
	}

	public void drawDeagle(GraphicsContext gc, Deagle deagle) {

		gc.drawImage(deagleSprite, deagle.getTempLocationX(), deagle.getTempLocationY());

	}
	public void drawHeart(GraphicsContext gc, HPUP heart) {
		gc.drawImage(heartSprite, heart.getTempLocationX(), heart.getTempLocationY());
	}

}
