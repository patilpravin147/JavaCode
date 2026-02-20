package InterviewQuestion;

public class reverseStringLastWord {

	public static void main(String[] args) 
	{
		
		String str="I Love Java";
		String words[]=str.split(" ");
		
		String lastWord=words[words.length-1];
		String reversed="";
		for(int i=lastWord.length()-1; i >=0;i--)
		{
			reversed=reversed+lastWord.charAt(i);
		}
		System.out.println(reversed);
		words[words.length-1]=reversed;
		
		String result=String.join(" ", words);
		
		System.out.println(result);
	}

}
