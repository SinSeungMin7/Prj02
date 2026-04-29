package operator;

import java.time.LocalDateTime;
import java.util.Scanner;

public class TestAge {

	public static void main(String[] args) {
		// 키보드로 데이터를 입력받아 datprivate String 처리
		// 키보드를 입력을 준비 : Scanner 은 Buffer 을 사용한다
		Scanner in = new Scanner(System.in);
				
		// 입력
		// 번호,  이름, 태어난 연도 , 성별
		// num, name, birthYear, gender
		//  1. 홍길동,   1998   , 남
		System.out.print("번호를 입력하세요 : ");  // print 와 println의 차이는 print은 한줄입력 println은 다음줄 입력
		int num = in.nextInt();
		in.nextLine(); // enter 무시
		
		System.out.println("이름을 입력하세요 : ");
		String name = in.nextLine(); // 문자열을 쓸땐 in.nextLine() 을 쓴다

		System.out.print("태어난 연도를 입력하세요(2002) : ");
		int birthYear = in.nextInt();
		in.nextLine(); // enter 무시
		
		System.out.println("성별을 입력하세요(남, 여) : ");
		String gender = in.nextLine();
				
		// 계산 : process
		// 나이 = 올해 - 태어난 연도
		// LocalDateTime today = LocalDateTime.now(); // 현재기준으로의 연도
		LocalDateTime today = LocalDateTime.now();
		int thisYear        = today.getYear();
		int age             = thisYear - birthYear;
		// 성인여부
		String adult = "";
		if (age >= 19) {
			adult = "어른";
		}
		else {
			adult = "어린이";
		}
		
		// 출력 : output
		// 번호 : 1
		// 이름 : 홍길동
		// 나이 : 
		// 성별 : 남
		// 성인 : 어른 / 어린이
		
		
		System.out.println("번호: " + num);
		System.out.println("이름: " + name);
		System.out.println("태어난 연도 : " + birthYear); 
		System.out.println("성별 : " +  gender);
		System.out.println("당신의 나이는 : " + age ); 
		System.out.println("성인 : " + adult);
	
		/*
		System.out.printf("번호 : %d ", num);
		System.out.printf("이름 : %s ", name);
		System.out.printf("성별 : %s ", gender);
		System.out.printf("태어난 연도 : %d ", birthYear);
		System.out.printf("성인 : %s \n", adult);
		*/
		
    	in.close();

	} // main end

} // class end
