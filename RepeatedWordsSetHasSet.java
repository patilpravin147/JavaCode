package InterviewQuestion;

import java.util.HashSet;
import java.util.Set;

public class RepeatedWordsSetHasSet 
{
	public static void main(String[] args) 
	{
		 String input = "Pravin is friend of the rohit and rohit is friend of Pravin";
		 
		 String [] words=input.split(" ");
		 
		 Set<String> unique= new HashSet<String>();
		 Set<String> repeated= new HashSet<String>();
		 
		 for(String word : words)
		 {
			 if(!unique.add(word))
			 {
				 repeated.add(word);
			 }
			 
		 }
		 System.out.println(input);
		 System.out.println("Repeated : "+repeated);
	}
}
