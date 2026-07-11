package basicsofjava;
import java.util.Scanner;

public class LetterUpperToLower {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Input : ");
        char ch = sc.next().charAt(0);

        if (ch >= 'a' && ch <= 'z') {
            ch = (char)(ch - 32);  
        } else if (ch >= 'A' && ch <= 'Z') {
            ch = (char)(ch + 32);  
        }

        System.out.println("Output : " + ch);
    }
}
