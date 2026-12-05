import java.util.Arrays;

class Playlist {
    private String[] songs;
    private int count;

    // Constructor to initialize the playlist with a fixed maximum capacity
    public Playlist(int maxSize) {
        if (maxSize <= 0) {
            throw new IllegalArgumentException("Playlist capacity must be greater than zero.");
        }
        this.songs = new String[maxSize];
        this.count = 0;
    }

    // Adds a song to the playlist if there is space available
    public boolean addSong(String songTitle) {
        if (songTitle == null || songTitle.trim().isEmpty()) {
            System.out.println("Invalid song title.");
            return false;
        }
        if (count >= songs.length) {
            System.out.println("Playlist is full. Cannot add: " + songTitle);
            return false;
        }
        songs[count] = songTitle;
        count++;
        return true;
    }

    // Returns a defensive copy containing only the songs added so far
    public String[] getSongs() {
        return Arrays.copyOf(songs, count);
    }

    // Returns the read-only count of songs currently in the playlist
    public int getSongCount() {
        return count;
    }
}

public class WEEK7_Q7 {
    public static void main(String[] args) {
        Playlist p = new Playlist(10);
        p.addSong("Song A");
        p.addSong("Song B");

        System.out.println("Total songs: " + p.getSongCount()); // Output: 2

        // Retrieve a safe copy of the songs
        String[] copy = p.getSongs();
        System.out.println("Original copy[0]: " + copy[0]); // Output: Song A

        // Attempt to modify the returned array from the outside
        copy[0] = "Hacked";
        System.out.println("Modified copy[0]: " + copy[0]); // Output: Hacked

        // Verify the internal playlist remains unchanged
        System.out.println("Playlist actual[0]: " + p.getSongs()[0]); // Output: Song A
    }
}