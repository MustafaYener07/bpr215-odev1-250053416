public class DownloadManager {
    private final CircularArrayQueue<Download> downloadQueue;
    private int pendingMb;

    public DownloadManager() {
        downloadQueue = new CircularArrayQueue<>();
        pendingMb = 0;
    }

    public void add(Download download) {
        if (download == null) {
            throw new IllegalArgumentException("İndirme nesnesi boş olamaz.");
        }
        downloadQueue.enqueue(download);
        pendingMb += download.getSizeMb();
    }

    public void processNext() {
        if (downloadQueue.isEmpty()) {
            System.out.println("Bekleyen indirme yok.");
            return;
        }
        Download nextDownload = downloadQueue.dequeue();
        pendingMb -= nextDownload.getSizeMb();
        System.out.println(nextDownload.getFileName() + " indirildi (" + nextDownload.getSizeMb() + " MB)");
    }

    public int getPendingMb() {
        return pendingMb;
    }

    public void printState() {
        System.out.println("Kuyruk: " + downloadQueue
                + " | Boyut: " + downloadQueue.size()
                + " | Kapasite: " + downloadQueue.capacity()
                + " | Bekleyen: " + pendingMb + " MB");
    }
}
