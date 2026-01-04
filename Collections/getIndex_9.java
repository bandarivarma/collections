package Collections;

import java.util.ArrayList;

public class getIndex_9
{

	public static void main(String[] args) 
	{
		ArrayList<Integer> a1 = new ArrayList<Integer>();
		a1.add(78);//this is 0 index value
		a1.add(12);//this is 1st index value
		a1.add(45);//this is 2nd index value
		a1.add(99);
		a1.add(16);
		System.out.println(a1.get(0));//get(Index) used for arraylist to retrive the corresponding index values ..this is insertion order
		System.out.println(a1.get(1));//get(Index) used for arraylist to retrive the corresponding index values..this is insertion order
    	System.out.println(a1.get(2));//get(Index) used for arraylist to retrive the corresponding index values..this is insertion order

	}

}
