import java.util.PriorityQueue;

public class Task002 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PriorityQueue<String> q=new PriorityQueue();
		q.add("Black");
		q.add("Green");
		q.add("Red");
		q.add("Orange");
		q.add("White");
		
		System.out.println("Test input:");
		for(String a:q){
			System.out.print(a+" ");
		}
		System.out.println("\nSample Output:Elements of the Priority Queue:");
		for(String a:q){
			System.out.println(a);
		}
	}

}
