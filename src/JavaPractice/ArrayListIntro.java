package JavaPractice;

import java.util.ArrayList;

public class ArrayListIntro {

	public static void main(String[] args) {
		
		ArrayList<String> a = new ArrayList<String>();
		a.add("Gourav");
		a.add("Deepthi");
		a.add("Addrika");
		
		for (int i =0; i<a.size(); i++)
		{
			String list = a.get(i);
			System.out.println(list);
			
		}
		Boolean dad = a.contains("mahesh");
		System.out.println(dad);
		
		

	}

}
