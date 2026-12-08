package com.parameterizedmethod;

public class CalculationExample {

	public int add(int i, int j)
	{
		int addition=i+j;
		return addition;
	}
	
	public int sub (int a, int b)
	{
		int sub = a-b;
		return sub;
	}
	
	public int mul (int x, int y)
	{
		int mul = x*y;
		return mul;
	}
	
	public static void main(String[] args) {
		CalculationExample calculationExample=new CalculationExample();
		int add = calculationExample.add(200,300);
		System.out.println("Addition of two number is:" +add);

		int sub=calculationExample.sub(500,200);
		System.out.println("Substraction of two number is:" +sub);
		
		int mul=calculationExample.mul(40,2);
		System.out.println("Multiplication of two number is:" +mul);
	}
}
