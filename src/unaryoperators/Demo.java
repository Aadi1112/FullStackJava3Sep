package unaryoperators;

public class Demo {

	public static void main(String[] args) {

//		int x=-100;
//		
//		System.out.println(-x); //unary   100
//		
//		System.out.println(+x);//unary plus  -100
//		

		// + + => +
		// + - => -
		// - + => -
		// - - => +

		// Student register ==> count++

//		int count=1;
//		
////		count++;  //incerase by 1
////		
////		count++;//incerase by 1
////		
////		count++;//incerase by 1
//		
////		System.out.println(count); //4
//		
//		count--; //decrease by 1
//		
//		count--;//decrease by 1
//		
//		System.out.println(count); //-1

		int a = 10, b = 5,c=3;
//                  
////		                    4 - 2 = 2
//		int result = a++ * (--b - --c);
//
//		System.out.println(result); // 17
//		
		
//		int result = a-- - ++b;
//
//		System.out.println(result); // 17
		
//		           //11 + 6
		int result=a++  +  b++;
		
		System.out.println(result); //15
		System.out.println(result);
		
		System.out.println(a);
		System.out.println(b);
		
		result=a+b;
		
		System.out.println(result);//17

//		System.out.println(a++);//100
//		System.out.println(a);//101

//		System.out.println(++a);//101

//		System.out.println(a--);//100
//		System.out.println(a);//99

//		System.out.println(--a);//99

	}
}
