package ICquestion;

public class MissingNum {
	public static void main(String[] args) {
		int arr[] = {1,2,3,5,6};
		
		for(int i =1;i<=arr.length+1;i++) { 
			
			boolean flag = false;
			
			for(int j = 0 ; j <arr.length;j++) {
				
				if(arr[j] == i) {
					flag = true;
					break;
				}	
			}
			
			if(!flag) {
				System.out.println("missing number "+ i);
				break;
			}
		}
	}
}
