package arrays;

public class ascending_order {

	public static void main(String[] args) {
		int arr[] = {50,10,40,20,30};
		int n = arr.length;
		for(int i =0; i<n; i ++) {
			for(int j = i+1; j<n; j++) {
				if(arr[i]>arr[j]) {
					int tem =arr[i];
					arr[i] = arr[j];
					arr[j] = tem;
					
				}
				
			}
			System.out.print(arr[i]+" ");

		}
	}

}
