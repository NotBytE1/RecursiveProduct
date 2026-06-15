import java.util.Scanner;

public class RecursiveProduct {

    // Recursive method to find the product
    public static int findProduct(int[] numbers, int index) {

        // Base case
        if (index == numbers.length) {
            return 1;
        }

        // Multiply current number by the rest
        return numbers[index] * findProduct(numbers, index + 1);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] numbers = new int[5];

        System.out.println("Enter 5 numbers:");

        // Get the numbers from the user
        for (int i = 0; i < 5; i++) {
            System.out.print("Number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        int product = findProduct(numbers, 0);

        System.out.println("\nProduct of the 5 numbers: " + product);

        input.close();
    }
}