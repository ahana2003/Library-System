public class Console {
    // ANSI Color Codes
    public static final String RESET = "\u001B[0m";
    public static final String GREEN = "\u001B[32m";
    public static final String RED = "\u001B[31m";
    public static final String YELLOW = "\u001B[33m";
    public static final String CYAN = "\u001B[36m";
    public static final String MAGENTA = "\u001B[35m";
    public static final String BLUE_BG = "\u001B[44m";

    public static void printMenuHeader(String title) {
        System.out.println(BLUE_BG + "==========================================================" + RESET);
        System.out.println(BLUE_BG + " " + title + " " + RESET);
        System.out.println(BLUE_BG + "==========================================================" + RESET);
    }

    public static void success(String message) {
        System.out.println(GREEN + "✅ SUCCESS: " + message + RESET);
    }

    public static void error(String message) {
        System.out.println(RED + "❌ ERROR: " + message + RESET);
    }

    public static void warning(String message) {
        System.out.println(YELLOW + "⚠️ WARNING: " + message + RESET);
    }

    public static void info(String message) {
        System.out.println(CYAN + message + RESET);
    }

    public static void log(String message) {
        System.out.println("  " + message);
    }

    public static void prompt(String message) {
        System.out.print(MAGENTA + "➡️ " + message + RESET);
    }
}