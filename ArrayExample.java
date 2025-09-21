public class ArrayExample {
    public static void main(String[] args) {
        // Declare and initialize array
        int[] numbers = {5, 10, 15, 20, 25};

        // Access and print elements
        System.out.println("First Element: " + numbers[0]);
        System.out.println("Last Element: " + numbers[numbers.length - 1]);

        // Using a loop to print all elements
        System.out.print("Array Elements: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
    }
}