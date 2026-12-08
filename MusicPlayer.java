
import javazoom.jl.player.Player;
import java.io.FileInputStream;

public class MusicPlayer {

    private Player currentPlayer;
    private int playbackId = 0;

    public synchronized void play(String filePath) {

        stop();

        int currentId = ++playbackId;

        Thread playbackThread = new Thread(() -> {

            Player newPlayer = null;

            try (FileInputStream file = new FileInputStream(filePath)) {

                newPlayer = new Player(file);

                synchronized (MusicPlayer.this) {

                    if (currentId != playbackId) {
                        newPlayer.close();
                        return;
                    }

                    currentPlayer = newPlayer;
                }

                System.out.println("\nNow playing: " + filePath);

                newPlayer.play();

                System.out.println("\nSong playback completed.");

            } catch (Exception e) {

                System.out.println("\nPlayback error: " + e.getMessage());

            } finally {

                synchronized (MusicPlayer.this) {

                    if (currentPlayer == newPlayer) {
                        currentPlayer = null;
                    }
                }
            }

        });

        playbackThread.start();
    }

    public synchronized void stop() {

        playbackId++;

        if (currentPlayer != null) {

            currentPlayer.close();
            currentPlayer = null;

            System.out.println("Music stopped!");

        } else {

            System.out.println("No music is currently playing.");

        }
    }
}
