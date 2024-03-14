import java.io.File;
import java.io.IOException;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
/*
 * Skapar en ljudfil och öppnar den.
 */

public class audioPlayer {
	Clip clip;

	AudioInputStream audioInputStream;
	public audioPlayer(String filePath) throws UnsupportedAudioFileException, IOException, LineUnavailableException {
		audioInputStream = AudioSystem.getAudioInputStream(new File(filePath).getAbsoluteFile());
		clip = AudioSystem.getClip();
		clip.open(audioInputStream);
	}
    public void play()  
    { 
    	clip.setFramePosition(0);
        clip.start(); 
          
    } 
    public void stop() {
    	clip.stop();
    }
}