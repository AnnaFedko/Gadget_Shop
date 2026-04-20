import java.util.ArrayList;

public class MP3 extends Gadget {
    private int availableMemory;
    private ArrayList<String> downloadedSongs;
    public MP3(String model, double price, int weight, String size, int mp3_memory) 
    {
        super(model, price, weight, size);
        this.availableMemory = mp3_memory;
        this.downloadedSongs = new ArrayList<>();
    }

    @Override 
    public String toString() { 
        return "MP3: " + getModel() + " | Free Space: " + availableMemory + "MB"; 
    }
    // This method returns a String so the FX Shop can display it in the LogArea2
    public String downloadMusic(String songName, int songSize) 
    {
        if (songSize <= availableMemory) {
            availableMemory=availableMemory-songSize;
            downloadedSongs.add(songName);
            return "Song Downloaded " + songName + ". Remaining memory: " + availableMemory + "MB";
        } else {
            return "Download failed: Not enough memory for " + songName;
        }
    }

    public String deleteMusic(String songName, int songSize)
    {
        if (downloadedSongs.contains(songName))
        { 
            downloadedSongs.remove(songName);
            availableMemory=availableMemory+songSize;
            //return "Available memory: "+availableMemory+" MB"; 
            return "Song " + songName + " deleted. Available memory: " + availableMemory + " MB"; 
        }
        else
        {
            return "Song " + songName +  " not found.";
        }

    }

    @Override 
    public String display() 
    {
        return super.display() + 
        "Available memory: " + availableMemory + " MB\n" +
        "Songs: " + downloadedSongs + "\n";
    }
}
