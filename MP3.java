import java.util.ArrayList;
/**
 * The MP3 class represents an MP3 player device.
 * It extends the Gadget class and adds functionality
 * for storing and managing music files.
 */

public class MP3 extends Gadget {
    private int availableMemory; // The amount of free memory available on the MP3 (in MB)
    private ArrayList<String> downloadedSongs; // A list storing the names of downloaded songs
    /**
     * Constructor for creating an MP3 object.
     * Calls the parent (Gadget) constructor and initializes
     * memory and song storage
     * the model name of the MP3 player
     * the price of the MP3
     * the weight of the MP3
     * the size/dimensions of the MP3
     * the initial available memory (MB)
     */
    public MP3(String model, double price, int weight, String size, int mp3_memory) 
    {
        super(model, price, weight, size); // Call parent constructor, as super call is used
        this.availableMemory = mp3_memory;
        this.downloadedSongs = new ArrayList<>();
    }

    /**
     * Returns a short description of the MP3 object.
     * Used when printing the object directly.
     * return formatted string with model and available memory
     */
    @Override 
    public String toString() { 
        return "MP3: " + getModel() + " | Free Space: " + availableMemory + "MB"; 
    }
    // This method returns a String so the FX Shop can display it in the LogArea2
    /**
     * Downloads a song to the MP3 player.
     * Checks if there is enough memory before adding the song.
     * the name of the song to download
     * the size of the song in MB
     * return message indicating success or failure
     */
    public String downloadMusic(String songName, int songSize) 
    {
        // Check if enough memory is available
        if (songSize <= availableMemory) {
            // Reduce available memory
            availableMemory=availableMemory-songSize;
            // Add song to the list
            downloadedSongs.add(songName);
            //shows that music was downloaded
            return "Song Downloaded " + songName + ". Remaining memory: " + availableMemory + "MB";
        } else {
            // Not enough memory
            return "Download failed: Not enough memory for " + songName;
        }
    }

    /**
     * Deletes a song from the MP3 player.
     * If the song exists, it is removed and memory is restored.
     * the name of the song to delete
     * the size of the song (to restore memory)
     * return message indicating result of the operation
     */
    public String deleteMusic(String songName, int songSize)
    {
        // Check if the song exists in the list
        if (downloadedSongs.contains(songName))
        { 
            // Remove song from list
            downloadedSongs.remove(songName);
            // Restore memory
            availableMemory=availableMemory+songSize;
            //show that song was deleted 
            return "Song " + songName + " deleted. Available memory: " + availableMemory + " MB"; 
        }
        else
        { // Song not found
            return "Song " + songName +  " not found.";
        }

    }

    /**
     * Displays full details of the MP3, including:
     * - basic gadget details (from parent class)
     * - available memory
     * - list of downloaded songs
     * return formatted string with all MP3 details
     */
    @Override 
    public String display() 
    {
        return super.display() + 
        "Available memory: " + availableMemory + " MB\n" +
        "Songs: " + downloadedSongs + "\n";
    }
}
