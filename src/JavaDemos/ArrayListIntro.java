package JavaDemos;

import java.util.ArrayList;
import java.util.List;

public class ArrayListIntro {

	public static void main(String[] args) {
		
		//Creating an array list
		List<String> carlist = new ArrayList<>();
		
		//Adding elements in the array list
		carlist.add("car1");
		carlist.add("car2");
		carlist.add("car3");
		carlist.add("car4");
		
		//calculating size of an array list
		int size = carlist.size();
		
		//Accessing elements of an arraylist
		String firstcar = carlist.get(0);
		String lastcar = carlist.get(size-1);
		
		//Changing elements of an array list
		System.out.println(size);
		System.out.println(firstcar);
		System.out.println(lastcar);
		carlist.set(1, "latestcar");
		
		System.out.println(carlist.get(0));
		System.out.println(carlist.get(1));
		
		//removing an elements from an array list
		carlist.remove(0);
		System.out.println(carlist.get(0));
		

	}

}
