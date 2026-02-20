package InterviewQuestion;

import java.util.Arrays;

public class AdditionOfStringNumber 
{
	public static void main(String[] args) 
	{
		String str="S1AA2GGG3AA4R10D"; 
		String[] numbers = str.split("[A-Za-z]");
		System.out.println(Arrays.toString(numbers));
		
		
	}
}
