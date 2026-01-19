package Basicprograms;
interface Bike
{
	void model();
	void tankcap();
}
class Yamahaa implements Bike{
	public void model() {
		System.out.println("Mt15");
	}
	public void tankcap() {
		System.out.println("10Liters");
	}
}
class BMW implements Bike{
	public void model() {
		System.out.println("BMW S 1000 RR");
	}
	 public void tankcap() {
		System.out.println("25Liters");
	}
	
	
}
public class InterfaceEg {
	public static void main(String[] args) {
		Yamahaa obj1 = new Yamahaa();
		BMW obj2 = new BMW();
		obj1.model();
		obj1.tankcap();
		obj2.model();
		obj2.tankcap();
	}

}
