import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;

public class Location extends Canvas {
	private int width = 1400;
	private int height = 900;
	private WaveHandler wHandler;
	
	public Location(Player player) {
		setWidth(width);
		setHeight(height);
		drawYourself();
		player.drawYourself(getGraphicsContext2D());
	}
	public void update(Player player, KeyCode keyPressed) {
			if (player.isMovementKey(keyPressed)) {
				GraphicsContext gc = getGraphicsContext2D();
				player.movePlayer(keyPressed);
				gc.clearRect(0, 0, getWidth(), getHeight());
				drawYourself();
				player.drawYourself(gc);
			}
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
