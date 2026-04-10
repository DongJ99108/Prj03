package array01;

import java.util.ArrayList;

public class TestArrayList01 {

	public static void main(String[] args) {
		
		// 실행할 때 크기가 변하는 List(배열이 아님)
		// ArrayList al : 의 요소는 object type
		/// Old 문법 - java 2(1.2) 버전의 문법
		ArrayList al = new ArrayList(); // ArrayList 는 객체이다.(크기가 늘거나 줄어들수 있는 목록이다)
		al.add("제니"); // al.get(0)
		al.add("지수"); // 1
		al.add("로제");
		al.add("리사"); // size() : 4 - 소괄호가 있다 = 함수다
		
		System.out.println( al ); // [제니, 지수, 로제, 리사] - 한번에 꺼냄
		for (int i = 0; i < al.size(); i++) {
			System.out.println(al.get(i)); // 하나씩 꺼냄
		}
		 al.add("카리나"); // 4
		 al.add("윈터"); // 5
		 al.add(163.5); // 6
		 System.out.println( al ); // size : 6
		 
		 // object 는 아무거나 type
		 String member = (String) al.get(4); // 강제형 변환 , (String) object
		 double height = (double) al.get(6);
		 // object 는 용량을 얼마나 차지하나
		  System.out.println(member + "," + height);
		
		 // new 문법 : Java 1.5
		 // <T> : generic 문법 - T는 class type 만 가능
		 // 안의 데이터는 T type 만 가능하다 - type 제한
		 // ArrayList<String> <- 뜻은 arraylist 의 요소는 String 만 가능하다는 뜻
		 ArrayList<String> girls = new ArrayList<String>();
		 girls.add("유진"); // 0
		 girls.add("티파니"); // 1
		 girls.add("태연"); // 2
		 // girls.add(168.3); // error
		 
		 System.out.println( girls );
		 girls.add("닝닝"); // 3
		 girls.add("유진"); // 4
		 System.out.println( girls );
		
		 // girls.remove("유진"); // 비추천 : 첫번째만 제거가능
		 girls.remove(4); 
		 System.out.println( girls ); 
		 
		 
		 // 태어난 연도 <int>
		 // ArrayList<int> bYears = new ArrayList<int>(); // class type 이 아니기 때문에 오류 error
		 // primitive type -> class type 변환
		 // Wrapper class 를 사용
		 // int     -> Integer -> 이것이 int 대체제로 쓰는 것
		 // short   -> Short
		 // long    -> Long
		 // byte    -> Byte
		 // char    -> Character
		 // float   -> Float
		 // Double  -> Double
		 // boolean -> Boolean
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
