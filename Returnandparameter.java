package method;

import java.util.Scanner;

public class Returnandparameter {
	Scanner sc=new Scanner(System.in);
	//without return and parameter
	void sumNum() { //definition part
		System.out.println("enter the number");
		int num1=sc.nextInt();
		int num2=sc.nextInt();
		System.out.println("The sum: "+(num1+num2));
	}
	public static void main(String[] args) {
		Returnandparameter r=new Returnandparameter();
		System.out.println("program starts");
		r.sumNum();//method calling
		System.out.println("program end");
	}

}
