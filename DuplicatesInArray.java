package ClassTasks;

public class DuplicatesInArray {
	public static void main(String[] args) {
		int arr[]= {5,2,8,5,9,4,8};
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]==arr[j]) {
					System.out.print(arr[i]+" ");
				}
			}
		}
	}
}
 