package myproject;

public class string_example{
	public static void main(String args[]) {
		String str="hello this is java class";
		String str1="hello";
		String str2="Hello";
		String str3="hii how are you";
		String str4="hello";
		String str5="1223";
		String str6="Java263";
		String str7="";
		String str8="   hello java";
		String str10="hi;how;are;you";
		System.out.println(str8.length());
		System.out.println(str2.toUpperCase());
		System.out.println(str3.toLowerCase());
		System.out.println(str3.charAt(9));
		System.out.println(str1.compareTo(str4));
		System.out.println(str1.compareToIgnoreCase(str2));
		System.out.println(str1.concat(str2));
		System.out.println(str3.contains("HII"));
		System.out.println(str1.contentEquals(str4));
		System.out.println(str5.endsWith("23"));
		System.out.println(str1.equals(str3));
		System.out.println(str1.indexOf("l"));
		System.out.println(str6.matches("[a-zA-Z]+\\d"));
		System.out.println(str5.matches("[0-9]"));
		System.out.println(str.isEmpty());
		System.out.println(String.join("|", str2,str3,str4));
		System.out.println(str1.lastIndexOf('l'));
		System.out.println(str1.replace('h','p'));
		System.out.println(str1.replaceFirst("hel", "tro"));
		String str9[]=str10.split(";");
		for(String i:str9) {
			
			System.out.println(i);
		}
		System.out.println(str6.startsWith("J"));
		System.out.println(str.subSequence(5, 12));
		char arr[]=str4.toCharArray();
		System.out.println(arr[0]);
		System.out.println(str8.trim());
		System.out.println(String.valueOf(9.8f));
		
		
		
	}

}
