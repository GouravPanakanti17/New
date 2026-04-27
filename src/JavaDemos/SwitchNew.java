package JavaDemos;

public class SwitchNew {

	public static void main(String[] args) {
		String course = "G ";
	switch(course.toLowerCase())
	{
	case "j":
		System.out.println("Java");
		break;
	case "p":
		System.out.println("python");
		break;
	case "t":
		System.out.println("Testing");
		break;
		
	default:
		System.out.println("Course not available");
	}
		
	 

	}

}
