package com;
public class ReversWoldInString {

	public static void main(String[] args) {
		revesWold("Swapnil Supekar");

	}

	
	public static void revesWold(String value) {

		String[] str = value.split(" ");
		String[] reStrings = null;

		for (String string : str) {
			System.out.println(revers(string));

		}

		StringBuilder stringBuilder = new StringBuilder();

	}

	public static StringBuilder revers(String vString) {
          
		StringBuilder stringBuilder=new StringBuilder();
		char ch[]=vString.toCharArray();
		for (int i = vString.length()-1; i > 0; i--) {
		 stringBuilder.append(ch[i]);	
		}
		return stringBuilder;
	}
}
