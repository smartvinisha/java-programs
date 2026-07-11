package strings;

public class Stringreverse {
	public static void main(String[] args) {
		String st="manojkumar";
		String res="";
		for(int i=st.length()-1;i>=0;i--) {
			res=res+st.charAt(i);
		}
		System.out.print(res);
	}

}
