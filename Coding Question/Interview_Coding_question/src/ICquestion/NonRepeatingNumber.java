package ICquestion;

public class NonRepeatingNumber {
	public static void main(String[] args) {
	
		int[] arr = {4, 2, 7, 2, 4, 8, 7};
		
		for (int i = 0; i < arr.length; i++) {
			
			boolean flag = false;
			
			for (int j = 0; j < arr.length; j++) {
				
				if(i!=j && arr[i]==arr[j]) {
					flag = true;
					break;
				}
				
			}
			
			if(!flag) {
				System.out.println("not repeating number "+ arr[i]);
				break;
			}
			
		}
		
	}
}
