package logic;
/**
 * Klass för scoreboard logiken. Hämtar/skriver en fil som det nuvarande scoret sparas på en ny rad. Skriver även ut scores.
 * @author maxha735
 */
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;


public class Scoreboard {
	private static ArrayList<String> scoreList;
    private static String SCORES_FILE = "Score/scores.txt";
    public Scoreboard() {
    	scoreList = new ArrayList<String>();
    }

    public static void saveScore(int score) {
        File file = new File(SCORES_FILE);
        try {
            if (!file.exists()) {
                file.getParentFile().mkdirs();
                file.createNewFile();
            }
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, true))) {
                writer.write(Integer.toString(score));
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void loadScores(GraphicsContext gc) {
        File file = new File(SCORES_FILE);
        try {
            if (!file.exists()) {
                file.getParentFile().mkdirs();
                file.createNewFile();
            }
            gc.setFill(Color.BLACK);
            gc.fillRect(0, 0, gc.getCanvas().getWidth(), gc.getCanvas().getHeight());
            int yPos = 100;
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                gc.setFont(new Font(40));
                gc.setFill(Color.GOLD);
                gc.fillText("HIGHSCORES", 700, 50);
                while ((line = reader.readLine()) != null) {
                    gc.setFont(new Font(25));
                    gc.setFill(Color.GOLD);
                    gc.fillText(line, 700, yPos);
                    yPos += 50;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


	public static ArrayList<String> getScoreList() {
		return scoreList;
	}
    
    
}
