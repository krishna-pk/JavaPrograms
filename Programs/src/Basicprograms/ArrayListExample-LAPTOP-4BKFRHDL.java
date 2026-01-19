package Basicprograms;
import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListExample {
	public static void main(String[] args) {
			ArrayList<Integer> arr =new ArrayList<>();
			arr.add(67);
			arr.add(678);
			arr.add(56);
			arr.add(4);
			arr.add(90);
			
			System.out.println(arr);
			arr.set(2, 11);
			System.out.println(arr);
			System.out.println(arr.contains(90));
			System.out.println(arr.clone());
			System.out.println(arr.size());
			//System.out.println(args.get(1));
			System.out.println(arr.indexOf(678));
			Iterator<Integer> itr = arr.iterator();
			System.out.println("Using Iterator");
			while(itr.hasNext()) {
				int e = itr.next();
				System.out.println(e);
			}
			
		}
		
		    
	}
