	import java.util.Random;
	import java.util.Timer;
	import java.util.TimerTask;

	import javafx.scene.canvas.GraphicsContext;
	import javafx.scene.image.Image;
	import javafx.scene.paint.Color;
	import javafx.scene.shape.Rectangle;

	public class Deagle extends Powerup {
		private Image deagleSprite;
		private int tempLocationX;
		private int tempLocationY;
		boolean collisionDetected = false;
		private Rectangle hitBox;
		private Timer timer = new Timer("Timer");
		private boolean pickedUp;

		public Deagle() {
			deagleSprite = new Image("Images/deagle.png", 60, 35, false, false);
			hitBox = new Rectangle(tempLocationX, tempLocationY, 60, 35);
			
		}

		public static int randomSpawnerX() {
			int randX = new Random().nextInt(1330 - 75) + 75;
			return randX;
		}

		public static int randomSpawnerY() {
			int randY = new Random().nextInt(830 - 75) + 75;
			return randY;
		}

		@Override
		public void spawnYourself(GraphicsContext gc) {
			tempLocationX = randomSpawnerX();
			tempLocationY = randomSpawnerY();
			gc.drawImage(deagleSprite, tempLocationX, tempLocationY);

		}

		public void drawYourself(GraphicsContext gc) {

			gc.drawImage(deagleSprite, tempLocationX, tempLocationY);
//			if (collisionDetected = true)
//				gc.setFill(Color.DARKGOLDENROD);
//			gc.fillRect(tempLocationX, tempLocationY, 32, 32);

		}
		
		public void getPower(Player player) {
			player.setDamage(player.getDamage() + 1);
			long delay = 10000L;
		    TimerTask change = new TimerTask() {
		        public void run() {
					player.setDamage(player.getDamage() - 1);
		        }
		};
	    timer.schedule(change, delay);
		}
		
		
		public void changeSprite(Player player) {
			player.setPoweredUp(true);
			long delay = 2000L;
		    TimerTask change = new TimerTask() {
		        public void run() {
		    		player.setPoweredUp(false);
		        }
		};
	    timer.schedule(change, delay);
		}
		
		public Rectangle getHitBox() {
			return new Rectangle(tempLocationX, tempLocationY, 50, 50);
		}

		public Image getDeagleSprite() {
			return deagleSprite;
		}

		public void setDeagleSprite(Image deagleSprite) {
			this.deagleSprite = deagleSprite;
		}

		public boolean isPickedUp() {
			return pickedUp;
		}

		public void setPickedUp(boolean pickedUp) {
			this.pickedUp = pickedUp;
		}
		

}
