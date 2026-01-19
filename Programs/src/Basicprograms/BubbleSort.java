package Basicprograms;

import java.util.Arrays;

public class BubbleSort {
	public static int[] bubbleSort(int[] arr){
		int count = 0;
		int n = arr.length;
		for(int i = 0;i<n-1;i++) {
			for(int j = 0 ;j<n-i-1;j++) {
				if(arr[j]>arr[j+1]) {
					int temp = arr[j+1];
					arr[j+1]=arr[j];
					arr[j]=temp;
					count++;
				}
			}
		}
				if(count == 0) return arr;
		return arr;
}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {10,13,26,32,35};
		    int[] sortedArr = bubbleSort(arr);
		    System.out.println("Sorted array (descending): " + Arrays.toString(sortedArr));
		}
}
