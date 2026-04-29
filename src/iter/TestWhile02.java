package iter;

public class TestWhile02 {

	public static void main(String[] args) {
		
		int sum1 = 0;
		for (int i = 1; i <= 10; i++) {
			sum1 = sum1 + i;
		}
		System.out.println("sum1=" + sum1);
	
	
		int sum2 = 0;
		int i = 1;
		while ( i <= 10) {
			sum2 = sum2 + i;
			 i++;
		}
		System.out.println("sum2=" + sum2);
		
		float f = 0.0f; // float형 실수 표기 
		for (int j = 1; j <= 10000; j++) {
			f = f + 0.1f;
		}
		System.out.println( f );

		double d = 0.0; // double 형  
		for (int j = 1; j <= 10000; j++) {
			d = d + 0.1f;
		}
		System.out.println( d );
		//컴퓨터는 실수형 계산이 정확하지않
		
	}

}
