package ICquestion;

import java.util.Iterator;

public class ReverseEachWord {
	public static void main(String[] args) {
		String str = "java is easy";
		String str2="";
		String word ="";
		
		for (int i = 0; i <str.length(); i++) {
			
			char ch = str.charAt(i);
			
			if(ch != ' ') {
				
				word += ch;
				
			}else {
				
				String rev ="";
				
				
				for(int j = word.length()-1;j >= 0;j--) {
				
					rev += word.charAt(j);
				
				}
				
				
				str2 += rev;
				
				word = "";
				
				str2 += ' ';
			}
		}
		String rev ="";
		for(int j = word.length()-1;j >= 0;j--) {
			
			rev += word.charAt(j);
		
		}
		
		str2 += rev;
		
		
		System.out.println(str2);
	}
}
