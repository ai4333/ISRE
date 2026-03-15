package utils;

public class VisualEffect {
    // Standard Red & Black ANSI Palette
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String BOLD_RED = "\u001B[1;31m";
    public static final String DIM_RED = "\u001B[2;31m";
    public static final String WHITE = "\u001B[37m";
    public static final String BOLD_WHITE = "\u001B[1;37m";
    public static final String GRAY = "\u001B[90m";
    public static final String BG_RED = "\u001B[41m";
    public static final String BLACK_TEXT = "\u001B[30m";

    public static void printHeader() {
        System.out.println(RED + "____________________________________________________________________" + RESET);
        System.out.println(BOLD_RED + "   _____  _____  _____  ______     [ OPEN_CODE ]" + RESET);
        System.out.println(BOLD_RED + "  |_   _|/ ____||  __ \\|  ____|    [ SYSTEM_STATUS: ACTIVE ]" + RESET);
        System.out.println(BOLD_RED + "    | | | (___  | |__) | |__       [ ENGINES: NEURAL_RECOGNITION ]" + RESET);
        System.out.println(BOLD_RED + "    | |  \\___ \\ |  _  /|  __|      [ AUTH: ROOT_ACCESS ]" + RESET);
        System.out.println(BOLD_RED + "   _| |_ ____) || | \\ \\| |____     [ CORE: ISRE_v4.2.0 ]" + RESET);
        System.out.println(BOLD_RED + "  |_____|_____/ |_|  \\_\\______|" + RESET);
        System.out.println(RED + "____________________________________________________________________" + RESET);
        System.out.println(BOLD_WHITE + "             INTELLIGENT STUDY RECOMMENDATION ENGINE" + RESET);
        System.out.println(RED + "--------------------------------------------------------------------" + RESET);
    }

    public static void printMenuOption(String id, String label) {
        System.out.printf("%s [%s%s%s]%s %s%-30s %s\n", RED, BOLD_WHITE, id, RED, RESET, BOLD_WHITE, label, RESET);
    }

    public static void printPanel(String title) {
        System.out.println("\n" + RED + ":: " + BOLD_WHITE + title.toUpperCase() + RED + " " + "=".repeat(Math.max(0, 40 - title.length())) + RESET);
    }

    public static void printInfo(String label, String value) {
        System.out.printf("%s %-20s %s %s%s%s\n", RED, label + " :", RESET, BOLD_WHITE, value, RESET);
    }

    public static void printSuccess(String message) {
        System.out.println(BOLD_RED + " [SYSTEM] " + BOLD_WHITE + message + RESET);
    }

    public static void printWarning(String message) {
        System.out.println(BG_RED + BLACK_TEXT + " ! WARNING " + RESET + " " + BOLD_RED + message + RESET);
    }

    public static void printDivider() {
        System.out.println(GRAY + "-".repeat(60) + RESET);
    }

    public static void printProgressBar(String label, double percentage) {
        int width = 20;
        int filled = (int) (percentage / (100.0 / width));
        StringBuilder bar = new StringBuilder();
        for (int i = 0; i < width; i++) {
            if (i < filled) bar.append("█");
            else bar.append("░");
        }
        System.out.printf("%s %-15s %s [%s%s%s] %.2f%%\n", 
            RED, label, RESET, RED, bar.toString(), RESET, percentage);
    }

    public static void clearScreen() {
        // ANSI escape sequence to clear screen and move cursor to top
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
