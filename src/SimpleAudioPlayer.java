import java.io.File;
import java.io.IOException;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class SimpleAudioPlayer {
//	private String filePath = "Sounds/hurt_c_08-102842.wav";
	Clip clip;

	AudioInputStream audioInputStream;
	public SimpleAudioPlayer(String filePath) throws UnsupportedAudioFileException, IOException, LineUnavailableException {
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