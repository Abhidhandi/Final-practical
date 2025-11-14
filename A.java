import java.util.*;

public class AutoBoxingExample {

    // Method to calculate sum using autoboxing/unboxing
    public static int calculateSum(List<Integer> list) {
        int sum = 0;
        for (Integer num : list) {   // unboxing happens here
            sum += num;              // Integer → int
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Integer> numbers = new ArrayList<>();

        System.out.print("Enter numbers separated by space: ");
        String input = sc.nextLine();

        String[] arr = input.split(" ");

        for (String s : arr) {
            // parsing string → Integer object
            Integer num = Integer.parseInt(s); // String → int → autoboxing to Integer
            numbers.add(num);
        }

        int totalSum = calculateSum(numbers);
        System.out.println("Sum of numbers = " + totalSum);
    }
}
