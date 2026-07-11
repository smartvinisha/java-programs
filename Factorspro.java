package loopingstatements;

public class Factorspro {
   public static void main(String[] args) {
	int num=12;
	int count=0;
	int sum=0;
	for(int i=1;i<=num;i++) {
		if(num%i==0) {
			System.out.println(i);
			count++;
			sum=sum+1;
		 }
		System.out.println("count of factors: "+count);
		System.out.println("sum of factors: "+sum);
	  }
	  
   }
  
}
    

