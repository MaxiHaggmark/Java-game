package logic;

/**
 * Klass för hanteringen av när två objekt kolliderar.
 * Tar in två hitboxes och ser ifall de rör varandra.
 * @author maxha735
 */
import javafx.scene.shape.Rectangle;

public class CollisionHandling {
	public boolean isColliding(Rectangle hitBox1, Rectangle hitBox2) {

		if (hitBox1.intersects(hitBox2.sceneToLocal(hitBox2.localToScene(hitBox2.getBoundsInLocal())))) {
			return true;
		}
		return false;
	}

}