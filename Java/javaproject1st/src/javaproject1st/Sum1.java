package javaproject1st;

public class Sum1 extends Sum{
	int add(int a,int b,int c)
	{
		int sum=a+b+c;
		System.out.println("Derived Class: "+sum);
		return sum;
	}
}
