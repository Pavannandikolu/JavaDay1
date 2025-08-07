package ClassTasks;
import java.util.*;
public class MissingNumber {
	public static void main(String[] args) {
		int arr[]= {1,2,3,4,6,7,8,9,10};
		int n=10;
		int expectedsum=n*(n+1)/2;
		int actualsum=0;
		for(int a:arr) {
			actualsum+=a;
		}
		int missingNum=expectedsum-actualsum;
		System.out.println(missingNum);
	}
}
