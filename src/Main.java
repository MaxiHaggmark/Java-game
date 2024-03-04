
import javafx.application.*;
import javafx.stage.Stage;
import javafx.scene.layout.*;
import javafx.scene.*;

public class Main extends Application {

	public static void main(String[] args) {
		 launch(args);
	}
	
	 public void start(Stage primaryStage) {
	        primaryStage.setTitle("Gundown Sundown");
	        primaryStage.setWidth(1400);
	        primaryStage.setHeight(925);

	     
	        Location location = new Location();
//	        WaveHandler wHandler = new WaveHandler;
//	        
	        HBox mainContent = new HBox(location);
//	        
	        Scene scene = new Scene(mainContent);
	        primaryStage.setScene(scene);
	        primaryStage.show();
	        
	    }

}
