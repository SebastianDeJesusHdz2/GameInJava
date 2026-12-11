package Musica;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.IOException;
import java.net.URL;

public class MusicPlayer {
    private final String filePath;
    private Clip clip;
    private boolean unavailable;

    public MusicPlayer(String filePath) {
        this.filePath = filePath;
    }

    public void playLoop() {
        if (clip != null || unavailable) return;
        URL source = getClass().getResource(filePath);
        if (source == null) {
            unavailable = true;
            return;
        }
        try (AudioInputStream input = AudioSystem.getAudioInputStream(source)) {
            clip = AudioSystem.getClip();
            clip.open(input);
            VolumeManager.registerMusicPlayer(this);
            clip.loop(Clip.LOOP_CONTINUOUSLY);
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException | IllegalArgumentException error) {
            stop();
            unavailable = true;
            System.err.println("Audio no disponible para " + filePath + ": " + error.getMessage());
        }
    }

    public void toggle() {
        if (clip == null) playLoop();
        else stop();
    }

    public void stop() {
        if (clip != null) {
            clip.close();
            clip = null;
        }
        VolumeManager.unregisterMusicPlayer(this);
    }

    public void setVolume(float volume) {
        if (clip != null && clip.isControlSupported(FloatControl.Type.MASTER_GAIN)) {
            FloatControl gain = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
            float decibels = volume == 0 ? gain.getMinimum() : (float) (20 * Math.log10(volume));
            gain.setValue(Math.max(gain.getMinimum(), Math.min(gain.getMaximum(), decibels)));
        }
    }
}
