
public class PrintNoCharNo {

	public static void main(String[] args) {
		

		printNoOfChar("ABC");
	}

	private static void printNoOfChar(String string) {
//		char ch=97;
//		//System.out.println(ch);
		string= string.toLowerCase();
		char chArr[]= string.toCharArray();
		for(char cha :chArr) {
			System.out.println(cha-96);
		}
		
	}

}
