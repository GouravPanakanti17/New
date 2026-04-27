package JavaPractice;

public class ArrayDemoUdemy {

		    public static void main (String[] args) {
		       int[] numbers = {1,2,3,4,5};
		       //System.out.println(numbers[0]);
		      // System.out.println(numbers[4]);
		       int count = 0;
		       
		       for(int i=numbers.length-1; i>=0 ; i--)
		       {
		           System.out.println(numbers[i]);
		       }
		       for(int i=0; i<numbers.length; i++)
		       {
		           count=count+1;
		       }
		       System.out.println("The total no of elements in the array are " +count);
		    }

}
