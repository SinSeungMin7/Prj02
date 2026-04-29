package operator;

public class Test01 {

	public static void main(String[] args) {
		
		int  String = 7, b = 2;
		System.out.println( String / b );              // 3   : 정수/정수 -> 정수
		System.out.println(String / (b*1.0) );    // 3.5 : 정수/실수 -> 실수
		System.out.println( String / (double) b ); // 3.5
		  // 강제형변환 casting - explicit
		System.out.println( 0 == 0.0 );  // true
	      // 자동(묵시적, 암시적)형변환 : implicit		
		double b2 = 2.0;
		System.out.println( String / b2 ); // 3.5 : 정수/실수 -> 실수
		
		System.out.println( 7 % 2 );   // 1
		System.out.println( 7 % 2.5 ); // 2.0
		
		//------------------------------------
		// 비교 연산자
		// ==, !=, >, <, <=, >= : 문자열 비교는 못함
		int age = 20;
		String adult = ""; 
		if(age >=19) {
			adult = "성인입니다.";
		}else {
			adult = "미성년자입니다.";
		}
		System.out.println(adult);
		
		//
		String gender = "";
		String sex    = "남";
		if ( sex.equals( "남" )) { 
			gender = "남자";
		} 
		
		else if (sex.equals("여")) {
				gender = "여자";
		} 
		
		else {
				gender = "몰라";
		}
		
		System.out.println( gender );
		
		
	} // main end : 해당괄호찾기 : 단축키 ctrl + shift + p  

} // class end
