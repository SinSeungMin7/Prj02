package condition;

import java.util.Arrays;
import java.util.Scanner;

public class TestSungjuk {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		// 입력
		// 이름,  국어, 영어, 수학
		// name, kor, eng, math
		// 홍길동, 100, 100, 100
		/*
		System.out.println("입력 : 이름, 국어, 영어, 수학");
		String line = in.nextLine();
		String [] li = line.trim().split(",");
		System.out.println(Arrays.toString(li));
		String name  = li[0];
		int kor      = Integer.parseInt(li[1].trim()); // int <- integer.parseInt(문자열)
		int eng      = Integer.parseInt(li[2].trim());
		int math     = Integer.parseInt(li[3].trim());
		*/
		
		System.out.println("이름을 입력하세요");
		String name = in.next();
		
		System.out.println("국어 성적을 입력하세요");
		int kor  = in.nextInt();
		
		System.out.println("영어 성적을 입력하세요");
		int eng  = in.nextInt();
		
		System.out.println("수학 성적을 입력하세요");
		int math = in.nextInt();
        
		
		// 계산
		int tot = kor + eng + math;
		double avg = tot / 3.0;
		
		// 출력
		// 등급 90 ~ 100    : A
		// 등급 80 ~ 89.99  : B
		// 등급 70 ~ 79.99  : C
		// 등급 60 ~ 69.99  : D
		// 등급 0 ~ 59.99   : F
		
		// 이름, 총점, 평균, 등급
		// name, tot, avg, grade
		// char 한글자 사용할때 쓴다 : 사용 메모리 줄이기위한목적
		String grade = "";
    	if ( avg >= 0 && avg <= 59.99 ) {
    		grade = "F학점 입니다";
    	} else if( avg >= 60 && avg < 70){
    			grade = "D학점 입니다";
    		}
    	  else if( avg >= 70 && avg < 80){
    	    	grade = "C학점 입니다";
    	  	}
    	  else if( avg >= 80 && avg < 90){
    	     	grade = "B학점 입니다";
    	    }
    	  else if( avg >= 90){
    	        grade = "A학점 입니다";
    	    }
    	  else {
    	        System.out.println("다시 정확히 입력하세요");
    	    }
    	
    	System.out.printf("이름 %s 총점 %d, 평균 %.2f, 등급 %s", name, tot, avg, grade );
    	                        // .2f : 소수점 2자리까지 다음번째 자리에서 반올림하여 표시
    	in.close();
	}
}
