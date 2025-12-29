package com.tka.Star.Constructor;
//==========Right===========
//public class Right {
//
//	 Right() {   // constructor
//	        for (int row = 1; row <= 5; row++) {
//	            for (int col = 1; col <= row; col++) {
//	                System.out.print("*");
//	            }
//	            System.out.println();
//	        }
//	    }
//	
//}

//==========Inverted============
public class Right {

    Right() {
        for (int row = 5; row >= 1; row--) {
            for (int col = 1; col <= row; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}