package Basicprograms;

import java.io.FileWriter;
import java.io.BufferedWriter;
public class FileHandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
		FileWriter f = new FileWriter("program.txt",true);
		BufferedWriter b = new BufferedWriter(f);
		
		
		b.write("HELLO GUYS THIS IS KRISHNA FROM CHENNAI");
		b.newLine();
		b.write("HEY IAM A COMPUTER STUDENT");
		b.append("CSE");
		b.write("djvfhjfjdkbjvmnbnb");
		b.close();
		System.out.println("Donee");
		
	}
		catch(Exception e) {
			System.out.println(e);}
		}

}
