package ClassTasks;
import java.util.Arrays;
import java.util.HashSet;
public class RemoveDuplicates {
	public static void main(String[] args) {
		int arr[]= {5,2,8,5,9,4,8,3,2};
		HashSet<Integer> newArr=new HashSet<>();
		for(int uniq:arr) {
			newArr.add(uniq);
		}
		System.out.print(newArr);
	}
}
