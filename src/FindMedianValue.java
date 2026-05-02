import java.util.Scanner;

public class FindMedianValue {

    public static void sortArrayAscending(int[] numbersArray) {
        for (int i = 0; i < numbersArray.length - 1; i++) {
            for (int j = 0; j < numbersArray.length - i - 1; j++) {
                if (numbersArray[j] > numbersArray[j + 1]) {
                    int temporaryNumber = numbersArray[j];
                    numbersArray[j] = numbersArray[j + 1];
                    numbersArray[j + 1] = temporaryNumber;
                }
            }
        }
    }

    public static int findMedianValue(int[] numbersArray) {
        sortArrayAscending(numbersArray);
        return numbersArray[numbersArray.length / 2];
    }

    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);

        System.out.println("Enter array size:");
        int arraySize = inputScanner.nextInt();

        int[] numbersArray = new int[arraySize];

        System.out.println("Enter array elements:");
        for (int index = 0; index < arraySize; index++) {
            numbersArray[index] = inputScanner.nextInt();
        }

        System.out.println("Median value is:");
        System.out.println(findMedianValue(numbersArray));
    }
}