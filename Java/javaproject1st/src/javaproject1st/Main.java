package javaproject1st;

public class Main {

	public static void main(String[] args) {
		Sum S2= new Sum1();
		S2.add(2, 3);
		((Sum1)S2).add(3,2,4);
	}

}
