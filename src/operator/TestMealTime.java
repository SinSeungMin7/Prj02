package operator;

import java.time.LocalDateTime;
// import java.util.Date;

public class TestMealTime {

	public static void main(String[] args) {
// 자동 import 완성해주는 단축키 : Ctrl + Shift + o - import 정리 - jsp X
//                          : Ctrl + Shift + m - 해당라인에 대한 import 작업 - jsp O    
		
		
		// 객체를 호출하는 방법 2가지
		// Date today = Date.valueOf("2000-03-10"); : 객체이름. 함수() 
		// new 객체()
		LocalDateTime now = LocalDateTime.now();
		// Date        today = new Date(); // import java.util.Date
		// Date        today = Date.valueOf("2000-03-10"); // import java.sql.Date
		int          hour = now.getHour();
		String   mealTime = "";
		
		System.out.println(" 현재 시간은 " + hour + " 시입니다 ");
		
		if(hour >= 6 && hour < 11) {
			mealTime = "아침식사";
		} else
			if(hour >= 11 && hour <= 14) {
			mealTime = "점심식사";
		} else
			if (hour >= 17 && hour <= 21) {
			mealTime = "저녁식사";
		} else
			if (hour >= 22 && hour <= 24){
			mealTime = "야식";
		} else {
			mealTime = "자라";
		}
		
		System.out.println(" " + mealTime);
		
		String title = "hello";
		System.out.println( title.toUpperCase() );
		
		String title2 = "HELLO";
		System.out.println( title2.toLowerCase() );
		
	}

}
