package ICquestion;

public class CountEachNumber {
		
		public static void main(String[] args) {
			
			int[] arr = {2,3,2,4,3,2,5};
			boolean[] visited =  new boolean[arr.length];
			
			System.out.println("elements  : frequency");
			for(int i = 0 ;i<arr.length;i++) {
			     int count=0;
			     if(visited[i]) {
			    	 	continue;
			     }
			     
				for (int j = 0; j < arr.length; j++) {
						if(arr[i]==arr[j]) {
							count++;
							visited[j]= true;
						}
				}
				
				System.out.println(arr[i]+"     :     "+count);
			}
		}
		
}
