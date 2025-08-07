package ClassTasks;
import java.util.Arrays;
public class KthLargest {
	public static void main(String[] args) {
		int arr[]= {3,9,4,8,6,7,10};
		int K=2;
		Arrays.sort(arr);
		System.out.print(arr[arr.length-K]);
	}
}
