public class FileManager {
    public void createFile(String fileName) {
        System.out.println("Creating file: " + fileName);
    }

    public void readFile(String fileName) {
        System.out.println("Reading file: " + fileName);
    }

    public void deleteFile(String fileName) {
        System.out.println("Deleting file: " + fileName);
    }

    public static void main(String[] args) {
        FileManager fm = new FileManager();
        fm.createFile("sample.txt");
        fm.readFile("sample.txt");
        fm.deleteFile("sample.txt");
    }
}