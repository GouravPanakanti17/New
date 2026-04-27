package JavaPractice;

import java.util.Random;

import org.apache.commons.lang3.RandomStringUtils;

public class GenerateRandomNumbersAndStrings {

	@SuppressWarnings("deprecation")
	public static void main(String[] args) {
		//Random rand = new Random();
		
		//int number = rand.nextInt();
		//System.out.println(number);
		
		String rand_number = RandomStringUtils.randomNumeric(4);
		System.out.println(rand_number);
		
		String rand_str = RandomStringUtils.randomAlphabetic(6);
		System.out.println(rand_str);
	}

}
