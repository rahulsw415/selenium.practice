package sample_project;

import java.util.Arrays;
import java.util.HashSet;

public class RemoveSpaceFromString {
	
	
	public static void removeSpace1() {
		
		String s1= "I am leaning Java";
		String s2=s1.replaceAll("\\s", "");
		String reverse= new StringBuilder(s2).reverse().toString();
		System.out.println("Reversed string is :"+reverse);
		System.out.println(s2.toLowerCase());
		System.out.println(s2);
		
		
	}
	
	
	public static void removeSpace2() {
		
		String s1= "I am leaning Java";
		String s2=s1.trim();
		//String s2=s1.replaceAll("\\s", "");
		System.out.println(s2);
		
		
	}
	public static void maxNumberInArray() {
		
		int[] a= {10,8,9,16};
		int max=a[0];
		int min=a[0];
		for(int i=0; i<a.length; i++) {
			if(a[i]>max) {
				max=a[i];
			}
			if(a[i]<min) {
				min=a[i];
			}
		}
		System.out.println("Min number in array is : "+min);
		System.out.println("Max number in array is : "+max);
		
	}
	
	public static void duplicateInArray() {
		
		String [] s= {"a", "a", "b", "c","d"};
		int [] a= {10,10, 12,14,16};
		
		HashSet<String> seen= new HashSet<>();
		HashSet<String> duplicate= new HashSet<>();
		
		HashSet<Integer> seen1= new HashSet<>();
		HashSet<Integer> duplicate1= new HashSet<>();
		
		for(String value:s) {
			if(!seen.add(value)) {
				duplicate.add(value);
			}
			
		}
		
		for(int value:a) {
			if(!seen1.add(value)) {
				duplicate1.add(value);
			}
			
		}
		for(int i=0;i<s.length; i++ ) {
			s[i]=s[i].toUpperCase();
		}
		
		
		for(String str: s) {
			//System.out.println("upper case array : "+Arrays.toString(s));
		}
		
		System.out.println("upper case array : "+Arrays.toString(s));
		System.out.println("duplicate in array (integer) is :"+duplicate1);
		System.out.println("duplicate in array (string) is :"+duplicate);
		
		
	}
	
	
	public static void main(String[] args) {
		//removeSpace1();
		//removeSpace2();
		//maxNumberInArray();
		duplicateInArray();

	}

}
