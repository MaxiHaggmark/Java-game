package graphics;

import javafx.animation.KeyFrame;

import javafx.animation.Timeline;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.util.Duration;
import logic.Game;
import logic.Grunt;
import logic.Player;
import logic.Scoreboard;
import logic.Sheriff;
import logic.WaveHandler;

public class GameRender extends Canvas {
	private Image hearts;
	private int width = 1400;
	private int height = 900;
	private Player player;
	private WaveHandler waveHandler;
	private Game game;
	private EntityRender eRender;
	private SpawnableRender wRender;
//	private GraphicsContext gc = getGraphicsContext2D();

	public GameRender(Game game, Player player, WaveHandler waveHandler) {
		this.game = game;
		this.player = player;
		wRender = new SpawnableRender();
		eRender = new EntityRender();
		this.waveHandler = waveHandler;
		hearts = new Image("Images/heart.png", 30, 30, false, false);
		this.setWidth(width);
		this.setHeight(height);
	}

	public void heartBar(Player player) {
		GraphicsContext gc = getGraphicsContext2D();
		for (int i = 0; i < player.getHealth(); i++) {
			gc.drawImage(hearts, i * 40 + 25, 0);
		}
	}

	public void scoreBar(WaveHandler waveHandler) {
		GraphicsContext gc = getGraphicsContext2D();
		gc.setFont(new Font(36));
		gc.setFill(Color.BLACK);
		gc.fillText("Score: " + waveHandler.getScore(), 1100, 30);
	}

	public void drawGame(WaveHandler waveHandler, Player player) {
		if (game.isGameActive()) {
			if (waveHandler.enemies.isEmpty() && waveHandler.sheriffs.isEmpty()) {
				waveOverlay(waveHandler.getWave());
			}
			GraphicsContext gc = getGraphicsContext2D();
			gc.clearRect(0, 0, getWidth(), getHeight());
			if (waveHandler.getWave() % 3 != 0) {
				gc.setFill(Color.DARKGOLDENROD);
				gc.fillRect(0, 0, gc.getCanvas().getWidth(), gc.getCanvas().getHeight());

				gc.setLineWidth(75);
				gc.setStroke(Color.SADDLEBROWN);
				gc.strokeRect(0, 0, gc.getCanvas().getWidth(), gc.getCanvas().getHeight());

				gc.setLineWidth(5);
				gc.setStroke(Color.BLACK);
				gc.strokeRect(35, 35, gc.getCanvas().getWidth() - 70, gc.getCanvas().getHeight() - 70);
			} else {
				gc.setFill(Color.AZURE);
				gc.fillRect(0, 0, gc.getCanvas().getWidth(), gc.getCanvas().getHeight());

				gc.setLineWidth(75);
				gc.setStroke(Color.SADDLEBROWN);
				gc.strokeRect(0, 0, gc.getCanvas().getWidth(), gc.getCanvas().getHeight());

				gc.setLineWidth(5);
				gc.setStroke(Color.BLACK);
				gc.strokeRect(35, 35, gc.getCanvas().getWidth() - 70, gc.getCanvas().getHeight() - 70);
			}

			eRender.drawPlayer(gc, player);
			heartBar(player);
			scoreBar(waveHandler);
			drawPowerUps();
			player.getGun().updateBullets();
			player.getWRender().renderBullets(gc, player.getGun());
			for (Grunt enemies : waveHandler.enemies) {
				Grunt.getGun().updateBullets();
				Grunt.getWRender().renderBullets(gc, Grunt.getGun());
			}

			for (Grunt enemies : waveHandler.enemies) {
				Grunt.getERender().renderGrunt(gc, enemies);
			}
			for (Sheriff sheriffs : waveHandler.sheriffs) {
				sheriffs.geteRender().renderSheriff(gc, sheriffs);
			}

			for (Grunt enemies : waveHandler.enemies) {
				if (enemies != null) {
					enemies.attack(player, player.getXLocation(), player.getYLocation());
				}
			}
			for (Sheriff sheriffs : waveHandler.sheriffs) {
				if (sheriffs != null) {
					sheriffs.attack(player, player.getXLocation(), player.getYLocation());
				}
			}
			endGame();
		}

	}

	public void showScores() {
		Scoreboard.loadScores(getGraphicsContext2D());
	}

	public void drawPowerUps() {
		GraphicsContext gc = getGraphicsContext2D();
		if (game.heart != null && !game.heart.isPickedUp()) {
			wRender.drawHeart(gc, game.heart);
		}
		if (game.deagle != null && !game.deagle.isPickedUp()) {
			wRender.drawDeagle(gc, game.deagle);
		}
	}

	public void waveOverlay(int Wave) {
		GraphicsContext gc = getGraphicsContext2D();
		game.setGameActive(false);
		gc.save();
		gc.setFont(new Font(48));
		gc.setFill(Color.RED);
		double width = this.getWidth();
		double height = this.getHeight();
		if (Wave < 100) {
			gc.fillText("Level " + Wave + " cleared!", width * 0.25, height * 0.5);

			new Timeline(new KeyFrame(Duration.seconds(2), e -> {
				gc.restore();
				gc.clearRect(0, 0, width, height);
				game.setGameActive(true);
//				drawGame(waveHandler, player);
			})).play();
		} else {
			gc.fillText("You died", width * 0.25, height * 0.5); // kommentaren under endGame()
		}
	}

	public void endGame() {
		if (player.getHealth() <= 0) {
			if (waveHandler.getScore() > 0) {
				Scoreboard.saveScore(waveHandler.getScore());
			}
			waveOverlay(400);
			showScores();
			game.setGameActive(false);
		}
	}

}
