import java.util.PriorityQueue;
import java.util.Scanner;

public class Task009 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PriorityQueue<Integer> q=new PriorityQueue();
		Scanner s=new Scanner(System.in);
	    q.add(10);
        q.add(14);
        q.add(36);
        q.add(16);
        q.add(22);
        q.add(70);
        q.add(82);
        q.add(89);
        q.add(25);
  System.out.println("Test input:"+q);
  System.out.println("\n");
  System.out.println("Sample Output Original Priority Queue: \n"+q);
  String a;
  System.out.print("Removes the first element : ");
  // a=s.nextLine();
  q.poll();
  System.out.println("Priority Queue after removing first element:\n"+q);
  
	}

}
