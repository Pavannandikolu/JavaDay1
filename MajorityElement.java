package ClassTasks;

public class MajorityElement {
	public static void main(String[] args) {
		int arr[]= {3,4,8,4,8,4,4,5,4};
		int count=0;
		int element=0;
		
		for(int num:arr) {
			if(count==0) {
				element=num;
				count=1;
			}else if(num==element) {
				count++;
			}else {
				count--;
			}
		}  
		
		for(int num:arr) {
			if(num==element) {
				count++;
			}
		}
		if(count>=arr.length/2) {
			System.out.println("Majority element is: "+element);
		}else {
			System.out.println("No majority");
		}
	}
}