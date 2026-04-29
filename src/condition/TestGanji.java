package condition;

// import java.util.Date;
import java.time.LocalDateTime;
import java.util.Scanner;

public class TestGanji {

	public static void main(String[] args) {
		// 표준 입력장치 : 키보드 System.in
		// 표준 출력장치 : 키보드 System.out
		// 표준 에러출력장치 : 키보드 System.err
		Scanner  in  = new Scanner(System.in);
				
		// 올해의 띠
		LocalDateTime today = LocalDateTime.now();
		int thisYear = today.getYear();
		 
		/*
		Date     now = new Date();     // java.util
		int     year = now.getYear();  // 126 -> 2026
		year         = year + 1900 ;
		int    month = now.getMonth() + 1; // (0~11) 2 -> 3  
		System.out.println( year + "," + month );
		*/
		
		String  ddi = "";
		switch ( thisYear % 12 ) {
		case  0: ddi = "원숭이"; break;
		case  1: ddi = "닭"   ; break;
		case  2: ddi = "개"   ; break;
		case  3: ddi = "돼지" ; break;
		case  4: ddi = "쥐"   ; break;
		case  5: ddi = "소"   ; break;
		case  6: ddi = "호랑이"; break;
		case  7: ddi = "토끼"  ; break;
		case  8: ddi = "용"   ; break;
		case  9: ddi = "뱀"   ; break;
		case 10: ddi = "말"   ; break;
		case 11: ddi = "양"   ; break;
		
		}
		// 태어난 연도 띠 출력
		// %d : 정수 decimal number      - 10진수
		// %o : 정수 octprivate String decimal number - 8진수
		// %x : 정수 hexprivate String number         - 16진수 255 -> ff
		// %s : 문자열 String 
		// %f : 실수 float, Double  ex)10.3f - 전체 10자리수를 소수이하 3자리로 반올림
		System.out.printf("올해연도는 %s년이고 %s띠 입니다 \n", thisYear, ddi);
		
		// 키보드 입력을 받아서 태어난 연도의 띠를 출력하라
		System.out.printf("태어난 연도를 입력하세요 : ");
		int birthYear = in.nextInt();
		
		switch ( birthYear % 12 ) { 
		case  0: ddi = "원숭이"; break;
		case  1: ddi = "닭"   ; break;
		case  2: ddi = "개"   ; break;
		case  3: ddi = "돼지" ; break;
		case  4: ddi = "쥐"   ; break;
		case  5: ddi = "소"   ; break;
		case  6: ddi = "호랑이"; break;
		case  7: ddi = "토끼"  ; break;
		case  8: ddi = "용"   ; break;
		case  9: ddi = "뱀"   ; break;
		case 10: ddi = "말"   ; break;
		case 11: ddi = "양"   ; break;
		}
	
		System.out.printf("%d년에 태어난 귀하의 띠는 %s띠 입니다.", birthYear, ddi);
    	in.close();

	}

}
