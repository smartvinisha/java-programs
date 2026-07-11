package javabasic;

public class Kongunadu{
    static int[] bubbleSort(int []num) {
	    boolean flag=true;
	    while(flag) {
		flag =false;
		for(int i=0;i<num.length-1;i++) {
			if(num[i]>num[i+1]) {
				int temp=num[i];
				num[i]=num[i+1];
				num[i+1]=temp;
				flag=true;
			}
		}
	}
	return num;
}
public static void main(String[] args){
	Kongunadu k=new Kongunadu();
	int eee[]= {5,8,4,6};
	int arr[]=bubbleSort(eee);
	for(int i=0;i<arr.length;i++) {
		System.out.println(arr[i]);
	}
}
}