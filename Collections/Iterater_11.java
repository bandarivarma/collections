package Collections;

import java.util. Iterator;

import java.util.LinkedHashSet;

public class Iterater_11
{

	public static void main(String[] args)
	{
		LinkedHashSet<Integer> a1 = new LinkedHashSet<Integer>();
		a1.add(78);
		a1.add(12);
		a1.add(45);
		a1.add(99);
		a1.add(16);
		Iterator<Integer> i1 = a1.iterator();//Iterator interface applicable for all types of collections i.e.,List,Queue,Set
		System.out.println(i1.next());
		System.out.println(i1.next());
		i1.remove();
		System.out.println(a1);
		System.out.println(i1.next());
		System.out.println(i1.hasNext());
		System.out.println(i1.next());
		System.out.println(i1.next());
		System.out.println(i1.hasNext());





		
	}

}
