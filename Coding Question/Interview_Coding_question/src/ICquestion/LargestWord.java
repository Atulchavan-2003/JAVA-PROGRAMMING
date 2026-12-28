package ICquestion;

public class LargestWord {
		public static void main(String[] args) {
			String str = "java is very powerful";
			String word = "";
			String largest ="";
			
			for (int i = 0; i < str.length(); i++) {
					
				char ch = str.charAt(i);
				
				if(ch != ' ') {
					word += ch;
				}else { 
					if(word.length() > largest.length()) {
					
					   System.out.println("hello");
					   largest = word;
					   
					}
					
				    word ="";
				}
			}
			
			
			if(word.length() > largest.length()) {
				
				
				   largest = word;
				   
			} 
			
			System.out.println("Largest word in String : "+largest);
			
		}
}
