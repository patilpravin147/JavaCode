package InterviewQuestion;

public class CountVovels 
{
	public static void main(String[] args) 
	{
		String str="automation";
		int count=0;
		
		char ch[]=str.toCharArray();
		
		 for(char c : ch) 
		 { 
			 //if(c=='a' || c=='e'|| c=='i'|| c=='o'|| c=='u') 
		 
			// count++;
			 System.out.println("aeiou".indexOf(c));
		 
		 }
		 
		//System.out.println(count);
		
	}
}
