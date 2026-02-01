package list;

import java.util.Iterator;
import java.util.LinkedList;

public class LinkedListisDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<Comparable> l = new LinkedList<Comparable>();
		l.add(100);
		l.add("welcome");
		l.add(15.5);
		l.add('A');
		l.add(true);
		System.out.println(1);
		System.out.println("Number of elements in Linked List:" + l.size());
		l.remove(1);
		System.out.println("After removing element from Linked List:" + 1);
		l.add(2, "python");
		System.out.println("After Insertion:" + 1);
		System.out.println(l.get(2));
		l.set(2, "c#");
		System.out.println("After replacing element:" + 1);
		System.out.println(l.contains("c#"));
		System.out.println(l.contains("c++"));
		System.out.println(l.isEmpty());
		System.out.println("Reading elements using for loop.....");
		for (int i = 0; i < l.size(); i++) {
			System.out.println(l.get(i));
		}
		System.out.println("Reading elements using for loop.....");
		for (Object e : l) {
			System.out.println(e);
		}
		

	}

}
