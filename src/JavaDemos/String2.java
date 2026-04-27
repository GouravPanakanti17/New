package JavaDemos;

public class String2 {

	public static void main(String[] args) {
		
		//Counting the elements
		String[] cars = new String[5];
		int length = cars.length;
		System.out.println(length);
		
		cars[0] = "First car";
		cars[3] = "second car";
		cars[2] = "meduim car";
		cars[4] ="last car";
		System.out.println(cars[4]);
		//System.out.println(cars[0]);
		
		cars[0] = "Initial car";
		System.out.println(cars[0]);
	
	}

}
