import java.util.Arrays;
import java.util.PriorityQueue;

public class Task010 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PriorityQueue<String> q=new PriorityQueue();
		q.add("Black");
		q.add("Red");
		q.add("Green");
		q.add("White");
		System.out.println("Test input :\n"+q);
		System.out.println("\n");
		System.out.println("Sample Output:Original Priority Queue:\n"+q);
		                              String[] arr = q.toArray(new String[0]);
		  System.out.println("Array containing all of the elements in the queue:\n"+ Arrays.toString(arr));
	}

}
