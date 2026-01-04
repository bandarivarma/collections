package Collections;

import java.util.ListIterator;
import java.util.ArrayList;


public class ListIterator_12 {

	public static void main(String[] args) {
		ArrayList<Integer> a1 = new ArrayList<Integer>();
		a1.add(78);
		a1.add(12);
		a1.add(45);
		a1.add(99);
		a1.add(16);
		ListIterator<Integer> i1 = a1.listIterator();//ListIterator interface applicable for only one type of collections i.e.,List,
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
