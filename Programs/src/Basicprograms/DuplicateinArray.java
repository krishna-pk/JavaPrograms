package Basicprograms;

//PROGRAM TO REMOVE DUPLICATE ELEMENT IN SORTED ARRAY WITHOUT USING ANY EXTRA SPACE
public class DuplicateinArray {

	public static void main(String[] args) {
		int[] arr={21,35,35,47,47,56,68,99,99};  // DECLARING ARRAY 
		int j=0;                                //TRACKS THE POSITION OF LAST UNIQUE ELEMENT
		for (int i=0;i<arr.length;i++) {
			if(arr[i]!= arr[j]) {
				j++;
				// SWAPPING PART
				int temp=arr[j];
				arr[j]=arr[i];
				arr[i]=temp;
			}
		}
for(int i=0;i<=j;i++) {
	System.out.println(arr[i]+" ");/*{21,35,47,56,69,99} j refers orginal 
	values so duplicateswill neglighted*/
}
}
}