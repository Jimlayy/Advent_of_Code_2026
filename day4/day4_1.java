import java.util.Set;

public class day4_1 {
    public static void main(String[] args) {
        Input barcodes = new Input("github/Advent_of_Code_2026/day4/day4.txt");

        int total_instructions = 0;
        for (String line : barcodes.lines) {
            for (char c : line.toCharArray()) {
                if (c != '?') {
                    break;
                } else {
                    line = line.substring(1);
                    if (line.isEmpty()) {
                        total_instructions += 1;
                        break;
                    }
                }
            }

            String instruction = "";
            for (int i = 0; i < line.length(); i++) {
                char character_at_i = line.charAt(i);
                instruction = instruction + character_at_i;
                if (instructionIsValid(instruction, line)) {
                    total_instructions += instruction.length();
                    System.out.println(line);
                    System.out.println(instruction.length());
                    break;
                }
            }
        }
        System.out.println(total_instructions);
    }

    private static boolean instructionIsValid(String instruction, String line) {
        String all_letters = "roygbv";
        for (int i = 0; i < instruction.length(); i++) {
            if (instruction.charAt(i) == '?') {
                for (int j = 0; j < all_letters.length(); j++) {
                    String try_instruction = instruction.substring(0, i) + all_letters.charAt(j) + instruction.substring(i + 1);
                    if (instructionIsValid(try_instruction, line)) {
                        return true;
                    }
                }
            } else {
                for (int j = 0; j < line.length(); j++) {
                if (!(line.charAt(j) == instruction.charAt((j + i) % instruction.length()) || line.charAt(j) == '?')) {
                    break;
                }
                if (j == line.length() - 1){
                    return true;
                }
            }
            }
        }
        return false;
    }
}
