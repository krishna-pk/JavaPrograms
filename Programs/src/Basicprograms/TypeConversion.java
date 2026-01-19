package Basicprograms;


public class TypeConversion {
	public static void main(String[] args) {
		int a =45;
		double b =12.5677;     // this is known as implicit data type convertion
		System.out.println(a+b);
		//explicit convertion
		double ah = 67.8709;
		System.out.println((int)ah);
		byte temperture=-2;
		byte battery=12;
		// in valid as it exceeds above 127 and -128byte val=678,val2=-899
		System.out.println(battery);
		System.out.println(temperture);
		long data= 80000000000000L;
		System.out.println("Your bank Balence:"+data);
		float data2=98.0089f;
		System.out.println(data2);
		char data3='k',data4='8';
		System.out.println(data3);
		System.out.println(data4);
		
		
	}

}
