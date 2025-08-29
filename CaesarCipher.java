import java.util.Scanner;

class CaesarCipher {

    // Encrypts text using shift s
    public static String encrypt(String text, int s) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (Character.isUpperCase(c)) {
                char ch = (char) (((c - 'A' + s) % 26 + 26) % 26 + 'A');
                result.append(ch);
            } else if (Character.isLowerCase(c)) {
                char ch = (char) (((c - 'a' + s) % 26 + 26) % 26 + 'a');
                result.append(ch);
            } else {
                // Keep non-alphabet characters unchanged
                result.append(c);
            }
        }
        return result.toString();
    }

    // Decrypts text by shifting backwards
    public static String decrypt(String text, int s) {
        return encrypt(text, -s); // reuse encrypt logic with negative shift
    }

    // Brute force decryption: tries all possible shifts
    public static void bruteForce(String text) {
        System.out.println("\nBrute-force results:");
        for (int shift = 1; shift < 26; shift++) {
            String attempt = decrypt(text, shift);
            System.out.println("Shift " + shift + ": " + attempt);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input: message
        System.out.print("Enter the message: ");
        String message = scanner.nextLine();

        // Choose operation
        System.out.print("Type 'encrypt', 'decrypt', or 'bruteforce': ");
        String operation = scanner.nextLine().toLowerCase();

        String result = "";

        if (operation.equals("encrypt")) {
            System.out.print("Enter the shift value: ");
            int shift = scanner.nextInt();
            result = encrypt(message, shift);

        } else if (operation.equals("decrypt")) {
            System.out.print("Enter the shift value: ");
            int shift = scanner.nextInt();
            result = decrypt(message, shift);

        } else if (operation.equals("bruteforce")) {
            bruteForce(message);
            scanner.close();
            return; // skip printing single result
        } else {
            System.out.println("Invalid operation.");
            scanner.close();
            return;
        }

        System.out.println("Result: " + result);
        scanner.close();
    }
}
