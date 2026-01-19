package Basicprograms;
public class BinSearch{
public static int BS(int[] arr,int target) {
	int min =0;
	int max=arr.length-1;
	while(min<=max) {
		int mid = min+(max-min)/2;
		if(arr[mid]==target) {
			return mid;
		}
		else if(arr[mid]>target) {
			max=mid-1;
		}
		else {
			min=mid+1;
		}
	}
	return -1;
}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int[] arr= {12,34,56,77,99,165};
int target=77;
int result=BS(arr,target);
if(result == -1) {
	System.out.println("not founded");
}
else {
	System.out.println("Target founded at index "+ result);
}
	}

}
