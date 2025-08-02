package myproject;
import java.util.*;
public class controlstatements {
public static void main(String args[]) {
	
	Scanner sc=new Scanner(System.in);
	
	System.out.printf("enter a number:");
	int a=sc.nextInt();	
	int sum=0;
	for(int i=a;i>0;i--) {
		if(a%i==0) {
			sum=sum+1;
		}

		
	}
	if(sum<=2) {
		System.out.println("prime number");
	}
	else {
		System.out.println("Not a prime number:");
	}
}
}
