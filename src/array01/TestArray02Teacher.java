package array01;

import java.util.Iterator;

public class TestArray02Teacher {

	public static void main(String[] args) {
		// 지수, 제니, 로제, 리사
		String [] bp     = { "지수", "제니", "로제", "리사" };
		double [] height = { 162,     163,    168.7,  166.5 };
		
		// 출력
		// 이름:     키:  cm
		for (int i = 0; i < bp.length; i++) {
			System.out.printf("이름:%s 키:%.2f cm \n\n", 
					           bp[i],    height[i]);
		}
		// 평균 키: (소수 이하 두자리로)
		double sum = 0.0;
		for (int i = 0; i < height.length; i++) {
			sum = sum + height[i];
			
		}
		
		double avg = sum / height.length;
	    System.out.println("평균 키:" + avg + "cm");
		
		
	    // 제일 큰 키:   로제 168.7cm
	    int    position  = -1; // 제일 큰 키를 가진 사람의 배열의 위치
	    double maxH = 0.0;
	    
	    for (int i = 0; i < height.length; i++) {
			if( maxH < height[i] ) {
				maxH = height[i];
				position  = i;
			}
		}
	    
	    int    pos  = 0;
	    double minH = height[0];
	    for (int i = 1; i < height.length; i++) {
			if( minH > height[i] ) {
				minH = height[i];
				pos  = i;
			}
		}
	    
	    
	    
	    
	    System.out.printf("제일 큰 키: %s %.2fcm",
	    		bp[position], height[position]);
	    
	    System.out.println();
		
	    // 제일 작은 키: 지수 162cm
	    System.out.printf("제일 작은 키: %s %.2fcm",
	    		bp[pos], height[pos]);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
































