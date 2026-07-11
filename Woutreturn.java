package method;

import java.util.Scanner;

public class Woutreturn {
	Scanner sc=new Scanner(System.in);
	//without return and with parameter
	
	void subNum(int num1,float num2) { //definition part
		System.out.println("The diff: "+(num1-num2));
	}
	public static void main(String[] args) {
		Woutreturn w=new Woutreturn ();
		System.out.println("program starts");
		w.subNum();
		int num1=50;
		w.subNum(num1=50);
		w.subNum();
		System.out.println("program end");
	}

}


}
