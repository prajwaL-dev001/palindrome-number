import java.util.Scanner;

public class PalindromeOperations {

    // Method to check palindrome
    static boolean isPalindrome(String str) {

        String reverse = "";

        // Reverse the string
        for (int i = str.length() - 1; i >= 0; i--) {
            reverse = reverse + str.charAt(i);
        }

        // Compare original and reversed string
        if (str.equalsIgnoreCase(reverse)) {
            return true;
        } else {
            return false;
        }
    }

    // Method to display palindrome characters
    static void palindromeCharacters(String str) {

        System.out.println("Characters in the string:");

        for (int i = 0; i < str.length(); i++) {
            System.out.println("Character at position " + i + " : " + str.charAt(i));
        }
    }

    // Method to count vowels
    static void countVowels(String str) {

        int vowels = 0;

        str = str.toLowerCase();

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i'
                    || ch == 'o' || ch == 'u') {

                vowels++;
            }
        }

        System.out.println("Number of vowels: " + vowels);
    }

    // Method to count consonants
    static void countConsonants(String str) {

        int consonants = 0;

        str = str.toLowerCase();

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch >= 'a' && ch <= 'z') {

                if (!(ch == 'a' || ch == 'e' || ch == 'i'
                        || ch == 'o' || ch == 'u')) {

                    consonants++;
                }
            }
        }

        System.out.println("Number of consonants: " + consonants);
    }

    // Method to count spaces
    static void countSpaces(String str) {

        int spaces = 0;

        for (int i = 0; i < str.length(); i++) {

            if (str.charAt(i) == ' ') {
                spaces++;
            }
        }

        System.out.println("Number of spaces: " + spaces);
    }

    // Method to count digits
    static void countDigits(String str) {

        int digits = 0;

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch >= '0' && ch <= '9') {
                digits++;
            }
        }

        System.out.println("Number of digits: " + digits);
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("      PALINDROME OPERATIONS      ");
        System.out.println("=================================");

        System.out.println("Enter a string:");
        String str = sc.nextLine();

        System.out.println("\nOriginal String: " + str);

        // Reverse String
        String reverse = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            reverse = reverse + str.charAt(i);
        }

        System.out.println("Reversed String: " + reverse);

        // Check palindrome
        if (isPalindrome(str)) {
            System.out.println("The string is a PALINDROME.");
        } else {
            System.out.println("The string is NOT a PALINDROME.");
        }

        // Display all operations
        palindromeCharacters(str);

        countVowels(str);

        countConsonants(str);

        countSpaces(str);

        countDigits(str);

        // Length of string
        System.out.println("Length of string: " + str.length());

        // Uppercase
        System.out.println("Uppercase: " + str.toUpperCase());

        // Lowercase
        System.out.println("Lowercase: " + str.toLowerCase());

        // Trimmed string
        System.out.println("Trimmed String: " + str.trim());

        System.out.println("=================================");
        System.out.println("         PROGRAM ENDED           ");
        System.out.println("=================================");

        sc.close();
    }
}