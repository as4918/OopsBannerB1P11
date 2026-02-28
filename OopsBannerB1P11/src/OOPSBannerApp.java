public class OOPSBannerApp {

    // ----------- Inner Static Class -----------
    static class CharacterPattern {

        private char character;
        private String[] pattern;

        // Constructor
        public CharacterPattern(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        // Getter for character
        public char getCharacter() {
            return character;
        }

        // Getter for pattern
        public String[] getPattern() {
            return pattern;
        }
    }

    // ----------- Utility Methods to create patterns -----------

    public static CharacterPattern createO() {
        return new CharacterPattern('O', new String[]{
                "  *****  ",
                " *     * ",
                " *     * ",
                " *     * ",
                " *     * ",
                " *     * ",
                "  *****  "
        });
    }

    public static CharacterPattern createP() {
        return new CharacterPattern('P', new String[]{
                " ******  ",
                " *     * ",
                " *     * ",
                " ******  ",
                " *       ",
                " *       ",
                " *       "
        });
    }

    public static CharacterPattern createS() {
        return new CharacterPattern('S', new String[]{
                "  *****  ",
                " *     * ",
                " *       ",
                "  *****  ",
                "       * ",
                " *     * ",
                "  *****  "
        });
    }

    // ----------- Main Method -----------
    public static void main(String[] args) {

        CharacterPattern O = createO();
        CharacterPattern P = createP();
        CharacterPattern S = createS();

        CharacterPattern[] word = {O, O, P, S};

        // Print banner using StringBuilder
        for (int row = 0; row < 7; row++) {

            StringBuilder line = new StringBuilder();

            for (CharacterPattern letter : word) {
                line.append(letter.getPattern()[row]).append("  ");
            }

            System.out.println(line.toString());
        }
    }
}