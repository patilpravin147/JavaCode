package InterviewQuestion;

import java.util.Arrays;

public class Anagram {

	public static void main(String[] args) 
	{
		String str1="listen";
		String str2="silent";
		
		if(str1.length()!=str2.length())
		{
			System.out.println("Strings lengths are not same hence these are not  ");
		}
		else
		{
			char []a=str1.toCharArray();
			char []b=str2.toCharArray();
			
			
			
			Arrays.sort(a);
			Arrays.sort(b);
			
			Arrays.toString(a);
			Arrays.toString(b);
			System.out.println(a);
			System.out.println(b);
			
			
		}
	}
}
