import java.util.Scanner;

public class Swapping {

    public static String swapCharacters(String input, int i, int j) {
        int length = input.length();

        // Check if positions are valid
        if (i < 0 || i >= length || j < 0 || j >= length) {
            return "Invalid index. Please enter values between 0 and " + (length - 1);
        }

        // If the positions are the same, return the original string
        if (i == j) {
            return input;
        }

        // Convert string to character array for swapping
        char[] chars = input.toCharArray();

        // Swap characters at positions i and j
        char temp = chars[i];
        chars[i] = chars[j];
        chars[j] = temp;

        // Return the resulting string
        return new String(chars);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input string
        System.out.print("Enter the string: ");
        String input = scanner.nextLine();

        // Input positions to swap
        System.out.print("Enter first index to swap (i): ");
        int i = scanner.nextInt();
        System.out.print("Enter second index to swap (j): ");
        int j = scanner.nextInt();

        // Perform swap and print result
        String result = swapCharacters(input, i, j);
        System.out.println("Resulting string: " + result);

        scanner.close();
    }
}
