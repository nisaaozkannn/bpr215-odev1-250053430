import java.util.NoSuchElementException;

public class DownloadManager {
    private CircularArrayQueue<Download> downloadQueue;
    private int pendingMb;

    public DownloadManager() {
        downloadQueue = new CircularArrayQueue<>();
        pendingMb = 0;
    }

    public void add(Download download) {
        if (download == null) {
            throw new IllegalArgumentException("Download cannot be null");
        }
        downloadQueue.enqueue(download);
        pendingMb += download.getSizeMb();
    }

    public void processNext() {
        if (downloadQueue.isEmpty()) {
            System.out.println("Bekleyen indirme yok.");
            return;
        }
        try {
            Download completed = downloadQueue.dequeue();
            pendingMb -= completed.getSizeMb();
            System.out.println(completed.getFileName() + " indirildi (" + completed.getSizeMb() + " MB)");
        } catch (NoSuchElementException e) {
            System.out.println("Bekleyen indirme yok.");
        }
    }

    public int getPendingMb() {
        return pendingMb;
    }

    public void printState() {
        System.out.println("Queue: " + downloadQueue
                + " | size: " + downloadQueue.size()
                + " | capacity: " + downloadQueue.capacity()
                + " | pendingMb: " + pendingMb);
    }
}