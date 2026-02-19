package myprograms;

public class MaxofThree {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 10;
        int b = 25;
        int c = 15;

        if (a > b && a > c) {
            System.out.println("Maximum number is: " + a);
        } 
        else if (b > a && b > c) {
            System.out.println("Maximum number is: " + b);
        } 
        else {
            System.out.println("Maximum number is: " + c);
        }
	}

}
