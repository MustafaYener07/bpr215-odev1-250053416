public class Main {
    public static void main(String[] args) {
   
        System.out.println("BPR215 Ödev 1 | Mustafa Yener Şahin | 250053416");
        System.out.println();

   
        System.out.println("=== Tarayıcı Geçmişi ===");
        BrowserHistory browserHistory = new BrowserHistory("https://alanya.edu.tr");
        browserHistory.printState();

        browserHistory.visit("https://obs.alanya.edu.tr");
        browserHistory.printState();

        browserHistory.visit("https://lms.alanya.edu.tr");
        browserHistory.printState();

        browserHistory.visit("https://github.com");
        browserHistory.printState();

        browserHistory.visit("https://docs.oracle.com");
        browserHistory.printState();

        System.out.println("-- İki kez geri --");
        browserHistory.back();
        browserHistory.printState();

        browserHistory.back();
        browserHistory.printState();

        System.out.println("-- Bir kez ileri --");
        browserHistory.forward();
        browserHistory.printState();

        System.out.println("-- Yeni sayfa ziyareti (ileri yığını temizlenir) --");
        browserHistory.visit("https://stackoverflow.com");
        browserHistory.printState();

        System.out.println("-- Geri gidilemeyene kadar back() --");
        while (browserHistory.back()) {
            browserHistory.printState();
        }
        boolean canGoBackFurther = browserHistory.back();
        System.out.println("Başlangıç sayfasında back() sonucu: " + canGoBackFurther);
        browserHistory.printState();

        System.out.println("-- Geçersiz adres denemesi --");
        try {
            browserHistory.visit("http://guvensiz-site.com");
        } catch (IllegalArgumentException exception) {
            System.out.println("Hata yakalandı: " + exception.getMessage());
        }
        browserHistory.printState();

       
        System.out.println();
        System.out.println("=== İndirme Yöneticisi ===");
        DownloadManager downloadManager = new DownloadManager();
        downloadManager.printState();

        Download[] firstBatch = {
                new Download("algoritma_notu.pdf", 12),
                new Download("bpr215_slayt.pptx", 18),
                new Download("calisma_sorulari.docx", 6),
                new Download("ders_programi.png", 4),
                new Download("egitim_videosu.mp4", 95),
                new Download("final_ozeti.pdf", 15)
        };

        System.out.println("-- İlk 6 indirme ekleniyor (kapasite 4 -> 8) --");
        for (Download download : firstBatch) {
            downloadManager.add(download);
            downloadManager.printState();
        }

        System.out.println("-- 3 indirme işleniyor --");
        for (int processedCount = 0; processedCount < 3; processedCount++) {
            downloadManager.processNext();
            downloadManager.printState();
        }

        Download[] secondBatch = {
                new Download("graf_ornekleri.zip", 24),
                new Download("hafta4_kodlar.zip", 10),
                new Download("kuyruk_sunumu.pptx", 20)
        };

        System.out.println("-- 3 indirme daha ekleniyor (dizi sonundan başa sarılma) --");
        for (Download download : secondBatch) {
            downloadManager.add(download);
            downloadManager.printState();
        }

        System.out.println("-- Kalan tüm indirmeler işleniyor --");
        while (downloadManager.getPendingMb() > 0) {
            downloadManager.processNext();
            downloadManager.printState();
        }

        System.out.println("-- Boş kuyrukta processNext() --");
        downloadManager.processNext();
        downloadManager.printState();
    }
}
