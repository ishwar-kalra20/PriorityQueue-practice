import java.util.PriorityQueue;

public class Task003 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PriorityQueue<String> q=new PriorityQueue();
		//q.add("Black");
		q.add("Green");
		q.add("Red");
		q.add("Orange");
		//q.add("White");
		
		System.out.println("Test input:");
		System.out.println(q);
		PriorityQueue<String> q1=new PriorityQueue();
		q1.add("Black");
		q1.add("White");
		q1.add("Pink");
		System.out.println(q1);
		System.out.println("Sample Output:Priority Queue1: "+q);
		System.out.println("Priority Queue2: "+q1);
		q.addAll(q1);
		System.out.println("New Priority Queue1:\n"+q);
	}

}
