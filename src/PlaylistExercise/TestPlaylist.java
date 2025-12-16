package PlaylistExercise;

public class TestPlaylist {
    public static void main(String[] args) {
        DoublyLinkedPlaylist playlist = new DoublyLinkedPlaylist();

        playlist.addSong("Zamansızlık");
        playlist.addSong("Blinding Lights");
        playlist.addSong("After Dark");
        playlist.addSong("Dark");

        playlist.showPlaylist();
        System.out.println();

        playlist.nextSong();
        playlist.nextSong();
        playlist.previousSong();
        playlist.showPlaylist();
    }
}

