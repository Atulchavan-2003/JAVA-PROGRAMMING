package ICquestion;

public class NonRepeated {
	
		public static void main(String[] args) {
			String str = "swiss";
			
			for (int i = 0; i < str.length(); i++) {
			   
				boolean flag = false;
			
				for (int j = 0; j < str.length(); j++) {
					 
					  if(i!=j && str.charAt(i)==str.charAt(j)) {
						  	flag = true;
						  	break;
					  }	   
				}
				
				if(!flag) {
					System.out.println(str.charAt(i)+" non repeated");
					break;
				}
			}
		}
}
