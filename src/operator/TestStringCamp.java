package operator;

import java.util.Scanner;

public class TestStringCamp {

	public static void main(String[] args) {
		Scanner in   = new Scanner(System.in);

		String name1 = "이순신";
		String name2 = "이순신";
		
		// 문자열 비교에 == 사용금지
		if( name1 == name2 ) // data가 아니라 주소를 비교하는것이다
			System.out.println("같은 문자열 입니다1");
		else
			System.out.println("다른 문자열 입니다1");
			
		System.out.println("이름을 입력하세요");
		String name3 = in.nextLine(); // 스트링일떈 next Line
		
		// 문자열 비교에 == 사용금지		
		if (name1 == name3)
			System.out.println("같은 문자열 입니다2");
		else
			System.out.println("다른 문자열 입니다2");
		
		// 문자열 비교는 .equals() 함수로 비교해야 데이터를 비교한다
		if (name1.equals(name3) == true ) // 데이터 비교 
			System.out.println("같은 문자열 입니다3");
		else
			System.out.println("다른 문자열 입니다3");
		
		//문자열 비교 compareTo()
//		int result = name1.compareTo(name3); // 이
		int result = "AA".compareTo("AC"); // -1
		System.out.println(result);
		// 결과 음수(앞이 작다)
		// 결과 0  (같은 문자열)
		// 결과 양수(앞이 크다)
    	in.close();

	}

}
