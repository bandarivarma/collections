package Collections;

import java.util.PriorityQueue;

public class pollMethod_10
{

	public static void main(String[] args)
	{
		PriorityQueue<Integer> a1 = new PriorityQueue<Integer>();
		a1.add(78);
		a1.add(12);
		a1.add(45);
		a1.add(99);
		a1.add(16);
		System.out.println(a1.poll());//this poll() will retrive the elements from object in the minimum heap order
		System.out.println(a1.poll());
		System.out.println(a1.poll());
		System.out.println(a1.poll());
		System.out.println(a1.poll());


	}

}
