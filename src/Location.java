import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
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
