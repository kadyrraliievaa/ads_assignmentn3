import java.util.Scanner;

public class CheckAnagramUsingSorting {

    public static void sortCharacters(char[] characters) {
        for (int i = 0; i < characters.length - 1; i++) {
            for (int j = 0; j < characters.length - i - 1; j++) {
                if (characters[j] > characters[j + 1]) {
                    char temporaryCharacter = characters[j];
                    characters[j] = characters[j + 1];
                    characters[j + 1] = temporaryCharacter;
                }
            }
        }
    }

    public static boolean checkIfStringsAreAnagrams(String firstWord, String secondWord) {
        if (firstWord.length() != secondWord.length()) {
            return false;
        }

        char[] firstWordCharacters = firstWord.toCharArray();
        char[] secondWordCharacters = secondWord.toCharArray();

        sortCharacters(firstWordCharacters);
        sortCharacters(secondWordCharacters);

        for (int index = 0; index < firstWordCharacters.length; index++) {
            if (firstWordCharacters[index] != secondWordCharacters[index]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);

        System.out.println("Enter first word:");
        String firstWord = inputScanner.nextLine();

        System.out.println("Enter second word:");
        String secondWord = inputScanner.nextLine();

        if (checkIfStringsAreAnagrams(firstWord, secondWord)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}