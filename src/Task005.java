import java.util.PriorityQueue;

public class Task005 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PriorityQueue<String> q=new PriorityQueue();
		q.add("Black");
		q.add("Red");
		q.add("Green");
		q.add("White");
		System.out.println("Test input : \n"+q);
		System.out.println("Sample Output:Original Priority Queue:\n"+q);
		q.removeAll(q);
		System.out.println("The New Priority Queue: "+q);
	}

}
