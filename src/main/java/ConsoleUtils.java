public class ConsoleUtils {
    public static final String GREEN = "\033[0;32m";
    public static final String RED = "\033[0;31m";
    public static final String YELLOW = "\033[0;33m";
    public static final String RESET = "\033[0m";


    public static void printProgress(int current, int total) {
        int width = 50;
        int progress = (int) ((double) current / total * width);
        String progressBar = "[" + "=".repeat(progress) + " ".repeat(width - progress) + "]";
        System.out.printf("\rScanning: %s %d/%d\n", progressBar, current, total);
    }
}
