package array01;

public class TestArray01 {

	public static void main(String[] args) {
		
		// 안유진  가을  레이  장원영  리즈  이서
		String[] ives = new String[6]; // 초기값이 없으면 숫자 필수 아니면 error 난다
		ives[0] = "안유진"; // 이런거 하나하나가 전부 변수(String name1 = "안유진"; 이거랑 같음)
		ives[1] = "가을";
		ives[2] = "레이";
		ives[3] = "장원영";
		ives[4] = "리즈";
		ives[5] = "이서";
		
		String [] ives2 = new String [] { // 초기값이 있으면 크기 사용을 못함
				"안유진",  "가을",  "레이",  "장원영",  "리즈",  "이서"
		};
		
		
		String [] ives3 = { // 초기값이 있으면 new String [] 생략이 가능하다 - 융통성 측면에서 좋음
				"안유진",  "가을",  "레이",  "장원영",  "리즈",  "이서"
		}; 
		
		// 배열 : Array - 같은 type 과 같은 이름을 가진 변수의 연속적인 모음
		// 배열은 실행중에 크기 변경이 불가능 - 변수를 추가 또는 삭제 불가능

		for (int i = 0; i < ives.length; i++) {
			System.out.println(ives[i] + " ");
		}
		System.out.println("\n===================");
		
		for (String ive : ives2) {
			System.out.println(ive + " ");
		}
		System.out.println("\n===================");
		
		// "이제"라는 멤버를 추가 : 배열은 크기가 정해지면 변경이 불가 => ArrayList를 사용
		ives[6] = "이제"; // ives3 에는 index6이 없다 - Exception 이 발생한다
		System.out.println(ives3[6]);
		// Exception : 실행하다가 발생한 오류
		/* Exception in thread "main" 
		java.lang.ArrayIndexOutOfBoundsException: 
		Index 6 out of bounds for length 6
		at array01.TestArray01.main(TestArray01.java:38) */
		
		
	}

}


























