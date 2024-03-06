import java.util.ArrayList;
import java.util.List;

import javafx.animation.Animation;
import javafx.geometry.Point2D;
import javafx.scene.Node;
import javafx.scene.shape.Circle;

public abstract class Sprite {
//	public Node node;
//	public boolean isDead = false;
//	
//	public Circle collisionBounds = new Circle(50);
//	
//
//	public boolean collide(Sprite sprite) {
//		if (collisionBounds == null || sprite.collisionBounds == null) {
//			return false;
//		}
//	    Circle bSphere = sprite.collisionBounds;
//	    Circle aSphere = collisionBounds;
//	    Point2D otherCenter = bSphere.localToScene(bSphere.getCenterX(), bSphere.getCenterY());
//	    Point2D thisCenter = aSphere.localToScene(aSphere.getCenterX(), aSphere.getCenterY());
//	    double dx = otherCenter.getX() - thisCenter.getX();
//	    double dy = otherCenter.getY() - thisCenter.getY();
//	    double distance = Math.sqrt(dx * dx + dy * dy);
//	    double minDist = bSphere.getRadius() + aSphere.getRadius();
//	    if (aSphere.intersects(
//	            bSphere.sceneToLocal(bSphere.localToScene(
//	            		bSphere.getBoundsInLocal())))) {
//	    }
//	 
//	    return (distance < minDist);
//	    
//	}
//	
//	public void removeSprite(CollisionHandling cHandle) {
//		cHandle.addSpritesToRemove(this);
//	}
}
