package loopingstatements;

public class Maximumnum {
	public static void main(String[] args) {
		int num=1234;
		int max=num%10;
		while(num>0) {
			int last=num%10;
		if(max<last) {
			 max=last;
		}
		num/=10;
	  }
	System.out.println(max);	
  }
}

