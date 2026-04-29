package operator;

import java.util.Random;
import java.util.Scanner;

public class Example {

	
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		
			System.out.println("나의 가위(1)바위(2)보(3)를 입력하시오 : (1~3)중 입력하시오 ");
			int user = in.nextInt();
			
//			System.out.printf("컴퓨터의 가위(1)바위(2)보(3)를 입력하시오 : (1~3)중 입력하시오 ");
//			int com = in.nextInt();
			
			//컴퓨터의 임의(Random)의 숫자를 자동으로 선택
			Random rnd = new Random();
			int    com = rnd.nextInt(3) + 1; // (0~2) + 1
			
			int game = user - com;
			
			String result = "";
			switch (game) {
			
			case 0: { result = "비겻습니다"; break;
			}
			case -1: { result = "졋습니다"; break;
			}
			case 2: { result = "졋습니다"; break;
			}
			case 1: { result = "이겻습니다"; break;		
			}
			case -2: { result = "이겻습니다"; break;
			}
			
			
			default:
				System.out.println("예시를 보고 (1~3중 입력하세요)");
			}
			System.out.printf("가위바위보 결과는? 나%d 컴퓨터%d %s\n\n",user ,com, result);
			System.out.println("게임을 종료합니다");
	    	in.close();
		
	}

}
