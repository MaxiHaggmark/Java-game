import javafx.application.*;
import javafx.stage.Stage;
import javafx.scene.layout.*;
import javafx.scene.*;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.animation.AnimationTimer;

public class Main extends Application {

	public static void main(String[] args) {
		launch(args);
	}

	public void start(Stage primaryStage) {

		primaryStage.setTitle("Gundown Sundown");
		primaryStage.setWidth(1416);
		primaryStage.setHeight(939);

		Player player = new Player(25, 50, 5, 100, 100);
		Location location = new Location(player);

//	        WaveHandler wHandler = new WaveHandler;
//	        

		HBox mainContent = new HBox(location);

		Scene scene = new Scene(mainContent);
		
		scene.setOnKeyPressed(event -> {
			KeyCode keyPressed = event.getCode();
			location.move(keyPressed);
		});
		
		primaryStage.setScene(scene);
		primaryStage.show();


		AnimationTimer gameLoop = new AnimationTimer() {
	        @Override
	        public void handle(long now) {
	         
	            location.update(System.currentTimeMillis()); 
	        }
	    };

	    gameLoop.start(); 
	}
	


}
