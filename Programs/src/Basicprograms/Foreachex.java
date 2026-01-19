package Basicprograms;

public class Foreachex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int[] arr= {12,34,55,78,65,43,23,56};
int total=0;
for(int a:arr) {
	int temp=a;
	total=total+temp;
	//System.out.println(total);
}
System.out.println(total);
String[] names= {"kevin","harry","bean","larrypage"};
for(String name:names) {
	System.out.println("helllo "+name);
}

	}

}
