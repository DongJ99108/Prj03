package array02;

import java.util.Iterator;

public class TestMArray01 {

	public static void main(String[] args) {
		// 배열의 배열 : 배열방의 요소가 배열
		// 다차원 배열 : 자바에서는 존재하지 않는다
		//  c# int [,]  arr = new int[3,4]  - 다차원 배열
		//  c# int [][] arr = new int[3][4] - 배열의 배열(2차원 배열 아님)
		// table : row 3 column 4
		int [][] table = new int [3][4];
		table[0][0] = 1;
		table[0][1] = 2;
		table[0][2] = 3;
		table[0][3] = 4;
		
		table[1][0] = 5;
		table[1][1] = 6;
		table[1][2] = 7;
		table[1][3] = 8;
		
		table[2][0] = 9;
		table[2][1] = 10;
		table[2][2] = 11;
		table[2][3] = 12;
		
		
		// 줄수 : table.length : 3
		// 칸수 : table[0].length : 4  arr[0] = new int [] {1, 2, 3, 4}
		// 칸수 : table[1].length : 5  arr[1] = new int [] {1, 2, 3, 4, 5}
		// 칸수 : table[2].length : 6  arr[2] = new int [] {1, 2, 3, 4, 5, 6}
		for (int i = 0; i < table.length; i++) {
			for (int j = 0; j < table[i].length; j++) {
				// System.out.printf( "%02d ", table[i][j] ); // 09
				System.out.printf( "%2d ", table[i][j] ); // 9
			}
			System.out.println();
		}

	}

}
