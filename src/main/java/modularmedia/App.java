package modularmedia;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== MODULAR MEDIA STREAMING SUITE ===\n");

        Playlist mainPlaylist = new Playlist("Main Playlist");
        boolean addMore = true;

        while (addMore) {
            System.out.println("Add media to playlist:");
            System.out.println("1. Local File\n2. Remote Stream");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            IMediaSource source;
            if (choice == 1) {
                System.out.println("Enter local filename:");
                String filename = scanner.nextLine();
                source = new LocalFileAdapter(filename);
            } else {
                System.out.println("Enter remote stream URL:");
                String url = scanner.nextLine();
                source = new ProxyMediaAdapter(new StreamAdapter(url));
            }

            // Choose renderer
            System.out.println("Choose renderer: 1=Software, 2=Hardware");
            int renderChoice = scanner.nextInt();
            scanner.nextLine();
            RendererStrategy renderer = (renderChoice == 1) ? new SoftwareRenderer() : new HardwareRenderer();

            // Create base media player
            BaseMediaPlayer basePlayer = new BaseMediaPlayer(source, renderer);
            MediaComponent player = basePlayer;

            // Decorator: Subtitle
            System.out.println("Add subtitles? (y/n)");
            String subChoice = scanner.nextLine();
            if (subChoice.equalsIgnoreCase("y")) {
                System.out.println("Enter subtitle language:");
                String lang = scanner.nextLine();
                player = new SubtitleDecorator(player, lang);
            }

            // Decorator: Equalizer
            System.out.println("Add equalizer? (y/n)");
            String eqChoice = scanner.nextLine();
            if (eqChoice.equalsIgnoreCase("y")) {
                player = new EqualizerDecorator(player);
            }

            // Add to playlist
            mainPlaylist.add(player);

            System.out.println("Add another media? (y/n)");
            String more = scanner.nextLine();
            if (!more.equalsIgnoreCase("y")) {
                addMore = false;
            }
        }

        // Optional sub-playlist
        System.out.println("\nDo you want to add a sub-playlist? (y/n)");
        String subListChoice = scanner.nextLine();
        if (subListChoice.equalsIgnoreCase("y")) {
            Playlist subPlaylist = new Playlist("Sub-Playlist");
            // You can repeat the above logic for sub-playlist items
            System.out.println("Demo: Adding one sample media to sub-playlist");
            IMediaSource sample = new LocalFileAdapter("sample_sub.mp3");
            MediaComponent subPlayer = new BaseMediaPlayer(sample, new SoftwareRenderer());
            subPlaylist.add(subPlayer);
            mainPlaylist.add(subPlaylist);
        }

        // Play main playlist
        System.out.println("\n--- Playing Full Playlist ---");
        mainPlaylist.play();

        System.out.println("\n=== SESSION ENDED ===");
        scanner.close();
    }
}
