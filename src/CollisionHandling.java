import java.util.ArrayList;
import java.util.Arrays;

import javafx.scene.image.Image;
import javafx.scene.shape.Rectangle;

public class CollisionHandling {

	private ArrayList<Image> spritesToRemove;

	public boolean isColliding(Rectangle hitBox1, Rectangle hitBox2) {
		System.out.println("Hej");
		if (hitBox1.intersects(hitBox2.sceneToLocal(hitBox2.localToScene(hitBox2.getBoundsInLocal())))) {
			System.out.println("Hej");
			return true;

		} else {
			return false;
		}
	}

	public void addSpritesToRemove(Image image) {
		spritesToRemove.add(image);
	}

	public void clearSprites() {
		if (spritesToRemove != null) {
			spritesToRemove.clear();
		}
	}

	public ArrayList<Image> getSpritesToRemove() {
		return spritesToRemove;
	}
	

}
