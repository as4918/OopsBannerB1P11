public class OOPSBannerApp {

    public static void main(String[] args) {

        // Inline Array Initialization (UC5)
        String[] banner = {

                String.join("  ",
                        "  *****  ",
                        "  *****  ",
                        " ******  ",
                        "  *****  "),

                String.join("  ",
                        " *     * ",
                        " *     * ",
                        " *     * ",
                        " *     * "),

                String.join("  ",
                        " *     * ",
                        " *     * ",
                        " *     * ",
                        " *       "),

                String.join("  ",
                        " *     * ",
                        " *     * ",
                        " ******  ",
                        "  *****  "),

                String.join("  ",
                        " *     * ",
                        " *     * ",
                        " *       ",
                        "       * "),

                String.join("  ",
                        " *     * ",
                        " *     * ",
                        " *       ",
                        " *     * "),

                String.join("  ",
                        "  *****  ",
                        "  *****  ",
                        " *       ",
                        "  *****  ")
        };

        // Same loop as UC4
        for (String line : banner) {
            System.out.println(line);
        }
    }
}