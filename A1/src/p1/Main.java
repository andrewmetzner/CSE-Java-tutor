package p1;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Type in your name: ");
		String name = sc.nextLine();
		
		System.out.println("Type in your age: ");
		int age = sc.nextInt();
		
		System.out.println("Your name: " + name + " / Your age: " + age);
	}

}
