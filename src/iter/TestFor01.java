package iter;

import java.util.Iterator;

public class TestFor01 {

	public static void main(String[] args) {
	
		int sum1 = 0;
		for (int i = 1; i <= 10; i++) {
			sum1 = sum1 + i;
		}
		System.out.println("sum1=" + sum1);
		
		
		String [] names = {
					"태연", "써니", "티파니", "효연", 
					"유리", "수영", "윤아", "서현"
				};//문자 배열 0~7 length:8, names[3]
		
		for (int i = 0; i < names.length; i++) {
			String name = names[i];
			System.out.print( name + "  " );
		}
		System.out.println();
		
		for (String name : names) {
			System.out.print(name + "  ");
		}
		System.out.println();

		
	}
		
}


