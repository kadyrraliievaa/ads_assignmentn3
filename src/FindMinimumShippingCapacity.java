import java.util.Scanner;

public class FindMinimumShippingCapacity {

    public static boolean checkIfCapacityIsEnough(int[] weightsArray, int allowedDays, int capacityLimit) {
        int usedDays = 1;
        int currentLoad = 0;

        for (int weight : weightsArray) {
            if (currentLoad + weight > capacityLimit) {
                usedDays++;
                currentLoad = 0;
            }
            currentLoad += weight;
        }

        return usedDays <= allowedDays;
    }

    public static int findMinimumRequiredCapacity(int[] weightsArray, int allowedDays) {
        int minimumCapacity = 0;
        int maximumCapacity = 0;

        for (int weight : weightsArray) {
            if (weight > minimumCapacity) {
                minimumCapacity = weight;
            }
            maximumCapacity += weight;
        }

        while (minimumCapacity < maximumCapacity) {
            int middleCapacity = minimumCapacity + (maximumCapacity - minimumCapacity) / 2;

            if (checkIfCapacityIsEnough(weightsArray, allowedDays, middleCapacity)) {
                maximumCapacity = middleCapacity;
            } else {
                minimumCapacity = middleCapacity + 1;
            }
        }

        return minimumCapacity;
    }

    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);

        System.out.println("Enter number of packages:");
        int arraySize = inputScanner.nextInt();

        int[] weightsArray = new int[arraySize];

        System.out.println("Enter package weights:");
        for (int index = 0; index < arraySize; index++9) {
            weightsArray[index] = inputScanner.nextInt();
        }

        System.out.println("Enter number of days:");
        int allowedDays = inputScanner.nextInt();

        System.out.println("Minimum required capacity is:");
        System.out.println(findMinimumRequiredCapacity(weightsArray, allowedDays));
    }
}