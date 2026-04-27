package JavaPractice;

public class Stringintro {

	public static void main(String[] args) {
		
		String s1 = new String("Deepthi");
		String s = "Gourav Panakanti Adilabad";
		String[] split = s.split(" ");
		
		for(int i=0; i<split.length; i++)
		{
			String print = split[i];
			System.out.println(print);
		}
		
		
		

	}

}
