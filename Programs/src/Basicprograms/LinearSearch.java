package Basicprograms;

public class LinearSearch {
	public static void LS(int[] arr,int target) {
		for(int i=0;i<arr.length;i=i+1) {
			if(arr[i]==target) {
				System.out.println("Target found at index "+i);
				break;
			}
	}}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {23,56,78,89,45};
		int target=89;
		LS(arr,target);

	}

}
