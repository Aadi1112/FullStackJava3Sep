package relationaloperators;

public class Demo {

	public static void main(String[] args) {
		
		//<  -> less than
		//>  -> greater than
		//<= ->less than equal to
		//>= ->greater than equal to
		//== -> equal to equal to
		//!= ->not equal to
		
		//These are used in decision making 
		//if if else else if nested if
		// age > 18 => driving license
		// age < 18 => minor
		//username=="Ram" -> login
		
		int a=100,b=100;
		                  //100 < 20 => nahi
		System.out.println(a < b);  //false
		                 //100 > 20 => ho
		System.out.println(a > b); //true
		                //100 <= 100  = ho equal aahe
		System.out.println(a <= b); //true
		
		System.out.println(a >= b);;//true
		               //100 == 100
		System.out.println(a == b);
		              //100 != 100 -> 
		System.out.println(a != b);
	}
}
