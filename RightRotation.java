package ClassTasks;
import java.util.*;
public class RightRotation {
	public static void main(String[] args) {
		RightRotation obj=new RightRotation();
		int arr[]= {5,2,9,4,6,3,8};
		int K=2;
		System.out.println("Original array"+Arrays.toString(arr));
		int res=obj.rightRotate(arr, K);
		System.out.println("Array after rotate "+Arrays.toString(arr));
	}
	
	public int rightRotate(int arr[], int K) {
		for(int r=0;r<K;r++) {
			int lastelement=arr[arr.length-1];
			for(int i=arr.length-1;i>0;i--) {
				arr[i]=arr[i-1];
			}
			arr[0]=lastelement;
		}
		return 0;
	}
}
