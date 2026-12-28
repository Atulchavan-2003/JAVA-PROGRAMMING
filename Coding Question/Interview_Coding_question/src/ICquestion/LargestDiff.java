package ICquestion;

public class LargestDiff {
	public static void main(String[] args) {
		int[] arr = {6,1,5,8,6,4};
		int diff=0;
		int min =9999999;
		int index = 0;
		for(int i = 0;i<arr.length;i++) {
			
			if(min > arr[i]) {
				min=arr[i];
				index = i;
			}
		}
		
		for(int i = index+1;i<arr.length;i++) {
			if(diff < arr[i]-min) {
				diff = arr[i]-min;
			}
		}
		
		System.out.println("largest difference "+diff);
	}
}
