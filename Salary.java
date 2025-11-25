package Salary;

import java.util.Scanner;

public class Salary {

	public static void main(String[] args) {
		final double Housing_Allowance = 2000.0;
		final double Transport_Allowance_Rate = 0.10;
		double baseSalary, totalSalary, transportAllowance;
		Scanner input = new Scanner(System.in);
		System.out.print("enter the based salary:");
		baseSalary = input.nextDouble();
		transportAllowance = baseSalary * Transport_Allowance_Rate;
		totalSalary = transportAllowance + Housing_Allowance;
		System.out.println("total salary=" + totalSalary + "SAR");
	}

}
