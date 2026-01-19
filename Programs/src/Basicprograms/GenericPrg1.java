package Basicprograms;

public class GenericPrg1 {
	
	 <T> void Ab(T t){
		System.out.println(t);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		GenericPrg1 a = new GenericPrg1();
		a.Ab(12);
		a.Ab("sand in the pot");
		a.Ab(89.67);

	}

}
