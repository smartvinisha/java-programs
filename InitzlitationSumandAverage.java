package arrays;

public class InitzlitationSumandAverage {
	public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 400, 50};
        int sum = 0;
        int length = numbers.length;

        
        for (int i = 0; i < length; i++) {
            sum = sum + numbers[i];
        }

        
        double average = (double) sum / length;

        System.out.println("Sum = " + sum);
        System.out.println("Average = " + average);
    }
}

