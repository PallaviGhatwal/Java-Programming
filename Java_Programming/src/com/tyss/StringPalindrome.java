package com.tyss;

public class StringPalindrome {
	public static void main(String[] args) {
		
		String str ="Madam";
		String rev="";
		
		for(int i=0; i<str.length(); i++) {
			rev = str.charAt(i) + rev;
		}
		
		System.out.println("Reverse:"+rev);
		
		if(str.equalsIgnoreCase(rev)) {
			System.out.println(str+" is Palindrome");
		}
		else {
			System.out.println(str+" is not Palindrome");
		}
				
	}

}
