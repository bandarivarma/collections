package Collections;

import java.util.Vector;

import java.util.Enumeration;


public class Emumeration_13
{

	public static void main(String[] args) 
	{
		Vector<Integer> a1 = new Vector<Integer>();
		a1.add(78);
		a1.add(12);
		a1.add(45);
		a1.add(99);
		a1.add(16);
		Enumeration<Integer> i1 = a1.elements();//enumaration interface application for only vect
		System.out.println(i1.nextElement());
		System.out.println(i1.hasMoreElements());
		
	}

}
