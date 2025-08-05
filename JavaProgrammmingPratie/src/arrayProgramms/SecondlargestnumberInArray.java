package arrayProgramms;

public class SecondlargestnumberInArray {

	public static void main(String[] args) {
		int[] numbers = {45, 87, 23, 76, 54}; // Sample array
        int largest = numbers[0];
        int secondLargest = numbers[0];

        // Step 1: Find the largest number
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > largest) {
                largest = numbers[i];
            }
        }

        // Step 2: Find the second largest number
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] != largest) {
                if (secondLargest == largest || numbers[i] > secondLargest) {
                    secondLargest = numbers[i];
                }
            }
        }

        System.out.println("Second largest number: " + secondLargest);

	}

}
