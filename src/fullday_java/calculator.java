package fullday_java;

import java.util.Scanner;

public class calculator {

	public static void main(String[] om) {
//		int no1 = 18;
//		int no2 = 20;
//		int add;
//		
//		add = no1 + no2;
//		System.out.println("Addition = " + add);
		
		Scanner sc = new Scanner(System.in);
		int no1,no2;
		
		System.out.println("Enter first number ");
		no1 = sc.nextInt();
		System.out.println("Enter two number :");
		no2 = sc.nextInt();
		
		int add = no1 + no2;
		System.out.println("Addition = "+ add);
		
		int sub = no1 - no2;
		System.out.println("Subtract = " + sub);
		
		int mul = no1 * no2;
		System.out.println("Multiplication = "+mul);
		
		int div = no1 / no2;
		System.out.println("Division = "+div);
		
	}
}
