
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Playlist playlist = new Playlist();
        MusicPlayer musicPlayer = new MusicPlayer();

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("     MUSIC PLAYLIST MANAGER");
            System.out.println("================================");
            System.out.println("1. Add Song");
            System.out.println("2. Delete Song");
            System.out.println("3. Display Playlist");
            System.out.println("4. Search Song");
            System.out.println("5. Play Song");
            System.out.println("6. Stop Music");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter song title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter MP3 file path: ");
                    String path = sc.nextLine();

                    playlist.addSong(title, path);
                    break;

                case 2:

                    System.out.print("Enter song title to delete: ");
                    String deleteTitle = sc.nextLine();

                    playlist.deleteSong(deleteTitle);
                    break;

                case 3:

                    playlist.displayPlaylist();
                    break;

                case 4:

                    System.out.print("Enter song title to search: ");
                    String searchTitle = sc.nextLine();

                    Song found = playlist.searchSong(searchTitle);

                    if (found != null) {
                        System.out.println("Song found: " + found.title);
                    } else {
                        System.out.println("Song not found!");
                    }
                    break;

                case 5:

                    System.out.print("Enter song title to play: ");
                    String playTitle = sc.nextLine();

                    Song song = playlist.searchSong(playTitle);

                    if (song != null) {
                        musicPlayer.play(song.filePath);
                    } else {
                        System.out.println("Song not found!");
                    }
                    break;

                case 6:

                    musicPlayer.stop();
                    break;

                case 7:

                    musicPlayer.stop();

                    System.out.println(
                        "Thank you for using Music Playlist Manager!"
                    );
                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}
