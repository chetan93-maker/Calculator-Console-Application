package com.calc;

import java.util.Scanner;

public class Calulator {

	public static double add(double num1, double num2) {
		return num1 + num2;
	}

	public static double substraction(double num1, double num2) {
		return num1 - num2;
	}

	public static double multiply(double num1, double num2) {
		return num1 * num2;
	}

	public static double division(double num1, double num2) {
		if(num2 == 0) {
			System.out.println("Error: Cannot Divide by zero!");
			return Double.NaN;
		}
		return num1 / num2;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("---Java Console Calculator---");
		boolean ContinueCalc = true;

		while (ContinueCalc) {
			System.out.println("Enter first number...");
			double a = sc.nextDouble();

			System.out.println("Enter second number...");
			double b = sc.nextDouble();

			System.out.println("Choose Operation:....");
			System.out.println("1.Addition(+)");
			System.out.println("2.Substraction(-)");
			System.out.println("3.Multiplication(*)");
			System.out.println("4.Division(/)");
			System.out.println("5.Exit");

			System.out.println("Enter choice:.....");
			int choice = sc.nextInt();

			double result = 0;

			switch (choice) {
			case 1:
				result = add(a, b);
				System.out.println("Result: " + result);
				break;
			case 2:
				result = substraction(a, b);
				System.out.println("result: " + result);
				break;
			case 3:
				result = multiply(a, b);
				System.out.println("result: " + result);
				break;
			case 4:
				result = division(a, b);
				System.out.println("result: " + result);
				break;
			case 5:
				ContinueCalc = false;
				System.out.println("Exiting calculator.... Thank you!");
				break;
			default:
				System.out.println("Invalid choice! Try again.");
			}

		}
		sc.close();
	}
}
