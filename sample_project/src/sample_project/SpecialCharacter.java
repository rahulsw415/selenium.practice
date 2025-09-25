package sample_project;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// Find the special character in input string

public class SpecialCharacter {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter string: ");
		String inputstr = sc.nextLine();
		specialchr(inputstr);
	}

	public static void specialchr(String inputstr) {
		Pattern pat = Pattern.compile("[^A-za-z0-9]");
		Matcher mat = pat.matcher(inputstr);
		StringBuilder spcChar = new StringBuilder();

		while (mat.find()) {
			spcChar.append(mat.group()).append(" ");

		}
		if (spcChar.length() > 0) {
			System.out.println("Input has " + inputstr + " has special character " + spcChar.toString().trim());
		} else {
			System.out.println("Input has " + inputstr + " has no special character ");

		}

	}

}
