package Musica;

public class VolumeManager {
    private static float volume = 0.4f;
    private static MusicPlayer activePlayer;

    public static void setVolume(float newVolume) {
        volume = newVolume;
        if (activePlayer != null) activePlayer.setVolume(volume);
    }

    static void registerMusicPlayer(MusicPlayer player) {
        if (activePlayer != null && activePlayer != player) activePlayer.stop();
        activePlayer = player;
        activePlayer.setVolume(volume);
    }

    static void unregisterMusicPlayer(MusicPlayer player) {
        if (activePlayer == player) activePlayer = null;
    }
}
