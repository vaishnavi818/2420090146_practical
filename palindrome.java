package myproject;
import java.util.*;
public class palindrome {
public static void main(String args[]) {
	System.out.println("enter a string:");
	Scanner sc=new Scanner(System.in);
	String str=sc.nextLine();
	
	StringBuilder sb=new StringBuilder(str);
	sb.reverse();
	System.out.println(sb.reverse());
	
	if(str.contentEquals(sb)) {
		System.out.println("palindrome");
	}
	else {
		System.out.println("Not a palindrome");
	}
}
	
	
	
	
	
}
