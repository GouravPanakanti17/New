package JavaDemos;

public class StringArray {

	public static void main(String[] args) {
		
	//Counting the elements
	String[] cars = {"car1","car2","car3"};
	int lenght = cars.length;
	System.out.println(lenght);
	
	//Accessing the elements
	String firstcar = cars[0];
	String lastcar = cars[lenght-1];
	System.out.println(firstcar);
	System.out.println(lastcar);
	
	//Changing the elements
	cars[1] = "new car";
	System.out.println(cars[1]);
	
	
	

	}

}
