import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class day5_1 {
    public static void main(String[] args) {
        Input input = new Input("github/Advent_of_Code_2026/day5/day5.txt");
        String inputText = input.text;
        ArrayList<String> buttons = new ArrayList<>();
        String build_button = "";
        for (int i = 0; i < inputText.length(); i++) {
            char character = inputText.charAt(i);
            if (character == '[') {
                build_button = "";
            } else if (character == ']') {
                buttons.add(build_button);
            } else {
                build_button += character;
            }
        }
        System.out.println(buttons.toString());

        
        Set<Integer> possible_numbers = new HashSet<>();
        ArrayList<String> button_sequence = new ArrayList<>();
        for (int i = 0; i < buttons.size(); i++) {
            for (int j = 0; j < buttons.size(); j++) {
                for (int k = 0; k < buttons.size(); k++) {
                    // 3 unique
                    button_sequence.add(buttons.get(i));
                    button_sequence.add(buttons.get(j));
                    button_sequence.add(buttons.get(k));
                    possible_numbers.add(calculateShownNumber(button_sequence));
                    button_sequence.clear();
                }
                // 2 unique
                button_sequence.add(buttons.get(i));
                button_sequence.add(buttons.get(j));
                possible_numbers.add(calculateShownNumber(button_sequence));
                // 2 of same button, 1 of another
                button_sequence.add(buttons.get(i));
                possible_numbers.add(calculateShownNumber(button_sequence));
                button_sequence.clear();
                // Other way around
                button_sequence.add(buttons.get(i));
                button_sequence.add(buttons.get(j));
                button_sequence.add(buttons.get(j));
                possible_numbers.add(calculateShownNumber(button_sequence));
                button_sequence.clear();
            }
            // 1/2/3 of same button
            button_sequence.add(buttons.get(i));
            possible_numbers.add(calculateShownNumber(button_sequence));
            button_sequence.add(buttons.get(i));
            possible_numbers.add(calculateShownNumber(button_sequence));
            button_sequence.add(buttons.get(i));
            possible_numbers.add(calculateShownNumber(button_sequence));
            button_sequence.clear();
        }

        int sum = 0;
        for (int num : possible_numbers) {
            sum += num;
        }
        System.out.println(sum);
    }

    static int calculateShownNumber(ArrayList<String> buttons) {
        String shown_number = "0";
        for (String button : buttons) {
            if (button.length() == 1) {
                if (shown_number == "0") {
                    shown_number = button.charAt(0) + "";
                } else {
                    shown_number += button.charAt(0);
                }
            } else if (button.charAt(0) == '*') {
                shown_number = Integer.toString((Integer.parseInt(shown_number) * (button.charAt(1) - '0')));
            } else if (button.charAt(0) == '/') {
                shown_number = Integer.toString((Integer.parseInt(shown_number) / (button.charAt(1) - '0')));
            } else if (button.charAt(1) == '-') {
                shown_number = shown_number.replace(button.charAt(0), button.charAt(3));
            } else if (button.charAt(0) == 'o') {
                shown_number = decimalToOctal(Integer.parseInt(shown_number));
            } else if (button.charAt(0) == 'b') {
                if (shown_number.length() == 1) {
                    shown_number = "0";
                } else {
                    shown_number = shown_number.substring(0, shown_number.length() - 1);
                }
            } else {
                System.out.println("Button wrong");
            }
        }
        return Integer.parseInt(shown_number);
    }

    static String decimalToOctal(int n) {
        if (n == 0) {
            return "0";
        }

        int[] octal = new int[32];
        int i = 0;

        while (n > 0) {
            octal[i++] = n % 8;
            n /= 8;
        }

        // Remainders in reverse order
        String result = "";
        for (int j = i - 1; j >= 0; j--) {
            result += Integer.toString(octal[j]);
        }
        return result;
    }
}