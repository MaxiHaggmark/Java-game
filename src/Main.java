
import javafx.application.*;
import javafx.stage.Stage;
import javafx.scene.layout.*;
import javafx.scene.*;
import javafx.scene.image.ImageView;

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
	        ImageView playerSprite = new ImageView(player.getSprite());
	        playerSprite.setLayoutX(player.getXLocation());
	        playerSprite.setLayoutY(player.getYLocation());
	        
	        HBox mainContent = new HBox(location, playerSprite);
//	        
	        Scene scene = new Scene(mainContent);
	        primaryStage.setScene(scene);
	        primaryStage.show();
	        
	    }

}
