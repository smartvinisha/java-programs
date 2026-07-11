package loopingstatements;

public class Reversingnumber {
	public static void main(String[] args) {
		int num=6767;
		int rev=0;
		int temp=num;
		while(num>0) {
		int last=num%10;
		rev=(rev*10)+last;
		num=num/10;
		}
		if(temp==rev) {
			System.out.println("palindrome");
		}
		else {
			System.out.println("not a palindrome");
		}
	}

}
