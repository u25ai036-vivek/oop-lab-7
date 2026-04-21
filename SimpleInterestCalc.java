package com.Lab7;

import java.util.Scanner;

import com.exceptionHandling.AgeNegativeException;

class PrincipleNegativeException extends Exception {
	public PrincipleNegativeException(String msg)
	{
		super(msg);
	}

}

class Balance
{
	double principle;
	float rate;
	int months;
	
	Balance(double p,float r,int m)
	{
		this.principle=p;
		this.rate=r;
		this.months=m;
	}
	
	Double SimpleInterest()
	{
		return principle*(double)(rate/100.00)*(double)(months/12.00);
	}
}
public class SimpleInterestCalc {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the principle Amount:");
		Double p=sc.nextDouble();
		
		
		if(p<0)
		{
			try
			{
				throw new PrincipleNegativeException("Negative amount is not Possible");
			}
			catch(PrincipleNegativeException ex)
			{
				ex.printStackTrace();
			}
		}
		
		else
		{
			System.out.print("Enter the rate of Interest:");
			Float r=sc.nextFloat();
			System.out.print("Enter the number of months:");
			Integer m=sc.nextInt();
			
			Balance b1=new Balance(p,r,m);
			
			System.out.println("The Simple Interest Amount is "+b1.SimpleInterest());
		}
		

	}

}
