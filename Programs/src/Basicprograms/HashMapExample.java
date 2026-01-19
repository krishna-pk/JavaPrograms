
package Basicprograms;

import java.util.HashMap;

public class HashMapExample { // Stores all in Key-Value Pair

	public static void main(String[] args) {
// Step1 : Creating Hashmap with key and value(Key = Integer , Value = String)
		HashMap <Integer,String> hash = new HashMap();
		// put(key,values) used to store data in hash map 
		hash.put(1,"krishna");
		hash.put(2, "Pavithra");
		hash.put(3, "Puppy");
		hash.put(4, "Jana");
		hash.put(5, "gghhhg");
		// putifAbs()  method is used to check if key is null replace the value otherwise don't do changes
		hash.putIfAbsent(5,"Dinosar");

		// Printing HashMap
		System.out.println("HashMap:"+hash);
		// get() is used to return value of the specfied key
		System.out.println("Value inside 3 is :"+hash.get(3));
		// works like for-each 
		hash.forEach((k,v)->System.out.println(k+"="+v));
		//used to remove the particular element
		//System.out.println(hash.remove(5));
		System.out.println("HashMap:"+hash);
		System.out.println(hash.containsKey(5));
		System.out.println(hash.containsValue("Jana"));
		System.out.println(hash.getOrDefault(5," null "));
		hash.replace(1,"Krishna");
		System.out.println(hash);
		hash.replace(3,"Puppy","Puppykutty");
		System.out.println(hash);

	}

}
