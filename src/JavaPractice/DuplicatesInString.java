package JavaPractice;

public class DuplicatesInString {

	public static void main(String[] args) {
		String str ="QA Testing QA Testing Automation";
		int  count = 0;
		char[] ch = str.toCharArray();
		
		for(int i=0; i< ch.length; i++)
		{
			for(int j=i+1; j<ch.length;	j++)
			{
				if(ch[i] == ch[j])
				{
					System.out.println("Duplicates in string are " +ch[i] );
					count = count+1;
				}
				
				
			}
		}
		System.out.println("Count of duplicates is " +count);

	}

}
