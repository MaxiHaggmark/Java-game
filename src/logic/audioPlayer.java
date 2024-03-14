package logic;


/**
 * Tar in en "filePath" som den läser in och gör en ljud snippet av filen.
 * Metoden play öppnar ljud snippeten på dess första frame och spelar den. 
 * @author maxha735
 */
import java.io.File;
import java.io.IOException;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class audioPlayer {
	Clip clip;

	AudioInputStream audioInputStream;

	public audioPlayer(String filePath) throws UnsupportedAudioFileException, IOException, LineUnavailableException {
		audioInputStream = AudioSystem.getAudioInputStream(new File(filePath).getAbsoluteFile());
		clip = AudioSystem.getClip();
		clip.open(audioInputStream);
	}

	public void play() {
		clip.setFramePosition(0);
		clip.start();

	}
}