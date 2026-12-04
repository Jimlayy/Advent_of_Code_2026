public class day4_2 {
    public static void main(String[] args) {
        Input barcodes = new Input("github/Advent_of_Code_2026/day4/day4.txt");
        String big_barcode = barcodes.text;

        int total_instructions = 0;
        for (char c : big_barcode.toCharArray()) {
            if (c != '?') {
                break;
            } else {
                big_barcode = big_barcode.substring(1);
                if (big_barcode.isEmpty()) {
                    total_instructions += 1;
                    break;
                }
            }
        }
        String instruction = "";
        for (int i = 0; i < big_barcode.length(); i++) {
            char character_at_i = big_barcode.charAt(i);
            instruction = instruction + character_at_i;
            if (instructionIsValid(instruction, big_barcode)) {
                total_instructions += instruction.length();
                break;
            }
        }
        System.out.println(total_instructions);
    }

    private static boolean instructionIsValid(String instruction, String line) {
        for (int i = 0; i < instruction.length(); i++) {
            for (int j = 0; j < line.length(); j++) {
                if (!(line.charAt(j) == instruction.charAt((j + i) % instruction.length()) 
                    || line.charAt(j) == '?' 
                    || instruction.charAt((j + i) % instruction.length()) == '?')) {
                    break;
                }
                if (j == line.length() - 1){
                    return true;
                }
            }
        }
        return false;
    }
}
