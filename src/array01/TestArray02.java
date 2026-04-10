package array01;

public class TestArray02 {

	public static void main(String[] args) {
		// 지수, 제니, 로제, 리사
		String [] bp     = { "지수", "제니", "로제", "리사" };
		double [] height = { 162,     163,    168.7,  166.5 };
		
		// 출력
		// 이름:     키:  cm
		// 평균 키: (소수 이하 두자리로)
		// 제일 큰 키:   로제 168.7cm
		// 제일 작은 키: 지수 162cm
		
		for (int i = 0; i < bp.length; i++) {
			System.out.println("이름: " + bp[i] + " 키: " + height[i] + "cm\n");
		}
		
		double tot = height[0] + height[1] + height[2] + height[3];
		double avg = tot / 4.00;
		
		System.out.print("평균 키: ");
		System.out.printf(" %6.2f", avg);
		System.out.print("cm");
		System.out.println();
		
		
		/* for (int i = 0; i < height.length; i++) {
			double aa = height[i];
			double bb = height[i+1];
			if(aa < bb) {
				aa = bb;
			}
		} */
		
		System.out.println("제일 큰 키: " + bp[2] + " " + height[2] + "cm");
		System.out.println("제일 작은 키: " + bp[0] + " " + height[0] + "cm");
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
































