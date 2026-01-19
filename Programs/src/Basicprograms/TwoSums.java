package Basicprograms;

//import java.util.Scanner;

public class TwoSums {

	public static void main(String[] args) {
		// TODO Auto-generated method stu
		TwoSums obj = new TwoSums();
		int[] arr= {12,4,8,5,2};
		int target = 20;
		int[] b=obj.twoSum(arr,target);
		for(int i =0;i<2;i++) {
		System.out.println(b[i]);}

	}
public int[] twoSum(int[] arr,int target) {
	int[] a = new int[2];
	for(int i=0;i<arr.length;i++) {
		for(int j=i+1;j<arr.length;j++) {
			if(arr[i]+arr[j] == target) {
				a[0]=i;
				a[1]=j;
				break;
			}}}
			return a;
}}
			
