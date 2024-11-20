package Musica;

import java.util.ArrayList;
import java.util.List;

public class VolumeManager {
    private static float volume = 0.5f;
    private static List<MusicPlayer> musicPlayers = new ArrayList<>();
    public static void setVolume(float newVolume) {
        volume = newVolume;
        for (MusicPlayer mp : musicPlayers) {
            mp.setVolume(volume);
        }
    }
    public static void registerMusicPlayer(MusicPlayer mp) {
        musicPlayers.add(mp);
        mp.setVolume(volume);
    }
    public static float getVolume() {
        return volume;
    }
}


