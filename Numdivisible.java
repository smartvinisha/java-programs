package whileloop;

public class Numdivisible {

    public static void main(String[] args) {
        int count = 0;
        int num = 1;

        while (count < 4) {
            if (num % 2 == 0 && num % 3 == 0 && num % 5 == 0) {
                System.out.println(num);
                count++;
            }
            num++;
        }
    }
}
