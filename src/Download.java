public class Download {
    private String fileName;
    private int sizeMb;

    public Download(String fileName, int sizeMb) {
        if (fileName == null || fileName.trim().isEmpty()) {
            throw new IllegalArgumentException;
        }
        if (sizeMb <= 0) {
            throw new IllegalArgumentException;
        }
        this.fileName = fileName;
        this.sizeMb = sizeMb;
    }

    public String getFileName() {
        return fileName;
    }

    public int getSizeMb() {
        return sizeMb;
    }

    @Override
    public String toString() {
        return fileName + " (" + sizeMb + " MB)";
    }
}
