import java.util.ArrayList;
import java.util.Arrays;

import javafx.scene.image.Image;
import javafx.scene.shape.Rectangle;

public class CollisionHandling {

	private ArrayList<Image> spritesToRemove;
	private ArrayList<HPUP> HPUPS;

	public CollisionHandling() {
		spritesToRemove = new ArrayList<Image>();
		HPUPS = new ArrayList<HPUP>();
	}

	public boolean isColliding(Rectangle hitBox1, Rectangle hitBox2) {

		if (hitBox1.intersects(hitBox2.sceneToLocal(hitBox2.localToScene(hitBox2.getBoundsInLocal())))) {
			return true;

		}

		return false;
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

	public ArrayList<HPUP> getHPUPS() {
		return HPUPS;
	}

}
