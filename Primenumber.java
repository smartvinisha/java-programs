package loopingstatements;

public class Primenumber {
    public static void main(String[] args) {
    	int num=99 ;
    	
    	int count=0;
    	for(int i=1;i<=num;i++) {
    		if(num%i==0) {
    			count++;
    		}
    	}
	if(count==2) {
		System.out.println(num+ "prime");
	}
	else {
		System.out.println(num+ " not a prime ");
	}
}
}
