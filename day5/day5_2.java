import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class day5_2 {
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
        getAllPossibleNumbersRecursive(buttons, possible_numbers, 0);

        int sum = 0;
        for (int num : possible_numbers) {
            sum += num;
        }
        System.out.println(sum);
    }

    static void getAllPossibleNumbersRecursive(ArrayList<String> buttons, Set<Integer> possible_numbers, int num) {
        if (num > 9999) {
            return;
        }

        possible_numbers.add(num);
        
        for (String button : buttons) {
            int new_num = calculateNewNumber(button, num);
            if (num == new_num || possible_numbers.contains(new_num)) {
                continue;
            }
            getAllPossibleNumbersRecursive(buttons, possible_numbers, new_num);
        }
        
        return;
    }

    static int calculateNewNumber(String button, int num) {
        String new_number = Integer.toString(num);
        if (button.length() == 1) {
            if (new_number == "0") {
                new_number = button.charAt(0) + "";
            } else {
                new_number += button.charAt(0);
            }
        } else if (button.charAt(0) == '*') {
            new_number = Integer.toString((Integer.parseInt(new_number) * (button.charAt(1) - '0')));
        } else if (button.charAt(0) == '/') {
            new_number = Integer.toString((Integer.parseInt(new_number) / (button.charAt(1) - '0')));
        } else if (button.charAt(1) == '-') {
            new_number = new_number.replace(button.charAt(0), button.charAt(3));
        } else if (button.charAt(0) == 'o') {
            new_number = decimalToOctal(Integer.parseInt(new_number));
        } else if (button.charAt(0) == 'b') {
            if (new_number.length() == 1) {
                new_number = "0";
            } else {
                new_number = new_number.substring(0, new_number.length() - 1);
            }
        } else {
            System.out.println("Button wrong");
        }
        return Integer.parseInt(new_number);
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
