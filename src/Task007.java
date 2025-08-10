import java.util.PriorityQueue;

public class Task007 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PriorityQueue<String> q=new PriorityQueue();
		q.add("Black");
		q.add("Red");
		q.add("Green");
		q.add("White");
		System.out.println("Test input : \n"+q);
		System.out.println("\n");
		PriorityQueue<String> q1=new PriorityQueue();
		q1.add("Black");
		q1.add("Orange");
		q1.add("Pink");
		q1.add("Red");
		System.out.println(q1);
		System.out.println("\n");
		System.out.println("Sample Output:First Priority Queue:\n"+q);
		System.out.println("Second Priority Queue:\n"+q1);
		for(String a:q){
			if(q1.contains(a)){
			System.out.println("Yes");
			}
			else{
				System.out.println("No");
			}	
		}
	}
}
