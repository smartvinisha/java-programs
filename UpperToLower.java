package basicsofjava;
import java.util.Scanner;

 public class UpperToLower{
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an alphabet character: ");
        char ch = sc.next().charAt(0);

        if (Character.isLowerCase(ch)) {
            System.out.println("Output : " + Character.toUpperCase(ch));
        } else if (Character.isUpperCase(ch)) {
            System.out.println("Output : " + Character.toLowerCase(ch));
        } else {
            System.out.println("Not an alphabet character.");
        }
        }
}
