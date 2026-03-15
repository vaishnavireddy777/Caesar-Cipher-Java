import java.util.Scanner;

public class CaesarCipher {

    public static String encrypt(String text, int shift) {
        String result = "";

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (Character.isLetter(ch)) {
                char base;

                if (Character.isUpperCase(ch)) {
                    base = 'A';
                } else {
                    base = 'a';
                }

                ch = (char) ((ch - base + shift) % 26 + base);
            }

            result += ch;
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = scanner.nextLine();

        System.out.print("Enter shift value: ");
        int shift = scanner.nextInt();

        String encrypted = encrypt(text, shift);

        System.out.println("Encrypted text: " + encrypted);

        scanner.close();
    }
}