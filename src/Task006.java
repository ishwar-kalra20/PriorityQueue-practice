import java.util.PriorityQueue;

public class Task006 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PriorityQueue<String> q=new PriorityQueue();
		q.add("Black");
		q.add("Pink");
		q.add("Green");
		q.add("Red");
		q.add("Orange");
		
		System.out.println("Test input:");
		System.out.println(q);
		System.out.println("Sample Output:Priority Queue:\n"+q);
		System.out.println("Size of the Priority Queue: "+q.size());
	}

}
