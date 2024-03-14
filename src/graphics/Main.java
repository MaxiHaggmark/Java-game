package graphics;
import javafx.application.*;

import javafx.geometry.Pos;
import javafx.stage.Stage;
import logic.Game;
import logic.Player;
import logic.WaveHandler;
import javafx.scene.layout.*;
import javafx.scene.*;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;

import java.io.IOException;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

import javafx.animation.AnimationTimer;

public class Main extends Application {

	public static void main(String[] args) {
		launch(args);
	}

	public void start(Stage primaryStage) {
//		try {
//			audioPlayer audioPlayer = new audioPlayer("sd");
//		} catch (UnsupportedAudioFileException e) {
//			e.printStackTrace();
//		} catch (IOException e) {
//			e.printStackTrace();
//		} catch (LineUnavailableException e) {
//			e.printStackTrace();
//		}
		primaryStage.setTitle("Gundown Sundown");
		Scene mainMenuScene = MainMenuScene(primaryStage);
		primaryStage.setScene(mainMenuScene);
		primaryStage.show();
	}

	private Scene MainMenuScene(Stage primaryStage) {
		VBox menuLayout = new VBox(10);
		menuLayout.setAlignment(Pos.CENTER);
		Image backgroundImage = new Image("Images/gundownbackground.png");
		BackgroundImage background = new BackgroundImage(backgroundImage, BackgroundRepeat.NO_REPEAT,
				BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT,
				new BackgroundSize(BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, true, true));
		Button startGameButton = new Button("Start the Gundown");
		Button exitButton = new Button("Exit");
		menuLayout.setBackground(new Background(background));
		menuLayout.getChildren().addAll(startGameButton, exitButton);

		startGameButton.setOnAction(e -> {

			startGame(primaryStage);
		});

		exitButton.setOnAction(e -> {
			Platform.exit();
		});

		return new Scene(menuLayout, 1400, 925);
	}

	public void startGame(Stage primaryStage) {

		primaryStage.setTitle("Gundown Sundown");
		primaryStage.setWidth(1400);
		primaryStage.setHeight(925);

		Player player = new Player(1, 5, 5, 100, 100);
		WaveHandler waveHandler = new WaveHandler(2);
		EntityRender eRender = new EntityRender();
		Game game = new Game(player, waveHandler);
		GameRender gRender = new GameRender(game, player, waveHandler);
		waveHandler.setGame(game);

		HBox mainContent = new HBox(gRender);

		Scene scene = new Scene(mainContent);

		scene.setOnKeyPressed(event -> {
			KeyCode keyPressed = event.getCode();
			player.movePlayer(keyPressed, eRender);
		});

		primaryStage.setScene(scene);
		primaryStage.show();

		AnimationTimer gameLoop = new AnimationTimer() {

			public void handle(long now) {
				if (waveHandler.isOverlayNeeded()) {
			        gRender.waveOverlay(waveHandler.getWave());
			        waveHandler.setOverlayNeeded(false);
			    }
				if (player.getHealth() <= 0) {
					gRender.waveOverlay(400);
				}
				game.update();
				gRender.drawGame(waveHandler, player);
			}
		};

		gameLoop.start();
	}

}
