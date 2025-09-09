package conditionalStatements;
import java.util.Scanner;
public class IFStatement {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Username");
		
//		String username=sc.next();
		
		String username=sc.nextLine();
		
		if(username.length()<=3)
		{
			System.err.println("Username should be atleast more than 5 characters");
		}

		if(!username.contains("@"))
		{
			System.err.println("Username must have @");
		}
		
		if(username.length()>3)
		{
			System.out.println("Welcome : "+username.toUpperCase());
		}
		//nextLine => it will read the value after the space
		//next() > will not read value after the space
		
		
//		System.out.println("Username : "+username.toUpperCase());
//		
//		System.out.println("Username : "+username.toLowerCase());
//		
//		System.out.println("Length of Username  : "+username.length());
//		
		
		//Scanner is Class present in java.util package
		//Scanner Class we need to import from java.util
		//Create the Object of Scanner Class(Scanner sc = new Scanner(System.in))
		//If you want to read the value from user/console you need to call 
		//Scanner Class methods thats why create the Scanner class object
		
		//int value => nextInt() method 
		//float => nextFloat() method
		//long => nextLong() method
		//String => next()
		//byte => nextByte()
		//short => nextShort()
		//boolean =>nextBoolean()
		//double => nextDouble()
		//char => next().charAt(0);
//		System.out.println("Enter Number");
//		int number; //How to take user input
//		
//		number=sc.nextInt(); //Read the integer value from console
//		
//		if(number>0)
//		{
//			System.out.println("Positive Number");
//		}
//		
//		if(number<0)
//		{
//			System.out.println("negative Number");
//		}
//		
		
		
		
		
		
		//Communitation , Technical SKkils =>JOB
//		int age=83;
//		
//		if(age<18) //true
//		{
//			System.out.println("You are Minor");
//		}
//		
//		if(age>=18) //false
//		{
//			System.out.println("You are major");
//		}
		
		
		
		
//		if(true)
//		{
//		System.out.println("Hello");
//		System.out.println("Hii");
//		System.out.println("Good Morning");
//		System.out.println("Welcome to aadiandjava");
//		}
//		
//		
//		System.out.println("We are Learning Java");

	}
}
