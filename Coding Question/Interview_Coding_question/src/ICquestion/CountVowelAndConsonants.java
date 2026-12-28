package ICquestion;

public class CountVowelAndConsonants {
	public static void main(String[] args) {
		String str = "programming";
		int vowel = 0, consonants = 0;
		str = str.toLowerCase();
		
		for (int i = 0; i <str.length(); i++) {
			char ch = str.charAt(i);
			
			if(ch == 'a'||ch == 'e'||ch == 'i'||ch == 'o'||ch == 'u') {
				vowel++;
			}else {
				consonants++;
			}
		}
		System.out.println("total "+ str.length());
		System.out.println(vowel +" vowel ");
		System.out.println(consonants + " consonants");
	}
}
