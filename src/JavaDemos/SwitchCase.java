package JavaDemos;

public class SwitchCase {

	public static void main(String[] args) {
		int mnum = 1;
		
		switch(mnum)
		{
		case 1:
			System.out.println("Jan");
			break;
		case 2:
			System.out.println("Feb");
			break;
		case 3:
			System.out.println("Mar");
			break;
		case 12:
			System.out.println("Dec");
			break;
		
		default:
			System.out.println("Invalid month selection");
		}

	}

}
