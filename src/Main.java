public class Main {
    public static void main(String[] args) {
        System.out.println("BPR215 Ödev 1 | Hayriye Nisa Özkan| 250053430");

        // 2. Tarayici senaryosu
        BrowserHistory browser = new BrowserHistory("https://home.org");
        browser.printState();

        browser.visit("https://alpha.org");
        browser.printState();

        browser.visit("https://beta.org");
        browser.printState();

        browser.visit("https://gamma.org");
        browser.printState();

        browser.visit("https://delta.org");
        browser.printState();

        browser.back();
        browser.printState();

        browser.back();
        browser.printState();

        browser.forward();
        browser.printState();

        browser.visit("https://epsilon.org");
        browser.printState();

        while (browser.back()) {
            browser.printState();
        }
        browser.printState();

        try {
            browser.visit("http://insecure.org");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        browser.printState();

        // 3. Indirme senaryosu (ilk harfleri farkli 9 dosya)
        DownloadManager manager = new DownloadManager();

        manager.add(new Download("arsiv.zip", 10));
        manager.printState();

        manager.add(new Download("belge.pdf", 5));
        manager.printState();

        manager.add(new Download("cizim.png", 8));
        manager.printState();

        manager.add(new Download("ders.mp4", 50));
        manager.printState();

        // 5. ve 6. eklemede kapasite 4'ten 8'e cikar
        manager.add(new Download("ek.docx", 4));
        manager.printState();

        manager.add(new Download("film.mkv", 120));
        manager.printState();

        // 3 indirmeyi isle
        manager.processNext();
        manager.printState();

        manager.processNext();
        manager.printState();

        manager.processNext();
        manager.printState();

        // 3 indirme daha ekle (dairesel kuyrukta sona gelip basa donus)
        manager.add(new Download("grafik.svg", 6));
        manager.printState();

        manager.add(new Download("harita.iso", 200));
        manager.printState();

        manager.add(new Download("istatistik.xlsx", 15));
        manager.printState();

        // Kalanlarin hepsini isle
        while (manager.getPendingMb() > 0) {
            manager.processNext();
            manager.printState();
        }

        // Bos kuyrukta bir kez daha processNext()
        manager.processNext();
        manager.printState();
    }
}
