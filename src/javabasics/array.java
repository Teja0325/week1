package javabasics;

public class array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	     int[] array = {90, 787, 67, 234, 908};
	        System.out.println(get2ndMax(array));
	    }

	    public static int get2ndMax(int[] array) {
	        int max = Integer.MIN_VALUE;
	        int ndMax = Integer.MIN_VALUE;

	        for (int i = 0; i < array.length; i++) {
	            if (array[i] > max) {
	                ndMax = max;
	                max = array[i];
	            } else if (array[i] > ndMax && array[i] != max) {
	                ndMax = array[i];
	            }
	        }
	        return ndMax;
	    }
	}