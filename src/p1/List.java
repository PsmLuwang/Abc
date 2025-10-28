package p1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
public class List
{
	public static void main(String args[])
	{		
		LinkedList ll=new LinkedList();
		
		ll.add(10);
		ll.add(20);
		ll.add(2,100);
		ll.add(30);
		ll.add(40);
		ll.add(50);
		ll.add(true);
		ll.add(2.5f);
		System.out.println(ll);
		
		ll.addFirst(1000);
		System.out.println(ll);//[1000, 10, 20, 100, 30, 40, 50, true, 2.5]

		ll.addLast(2000);
		System.out.println(ll);//[1000, 10, 20, 100, 30, 40, 50, true, 2.5, 2000
		
		ll.offer(80);
		System.out.println(ll);//[1000, 10, 20, 100, 30, 40, 50, true, 2.5, 2000, 80]
		
		System.out.println(ll.peek());//1000
		
		System.out.println(ll);//[1000, 10, 20, 100, 30, 40, 50, true, 2.5, 2000, 80]
		
		System.out.println(ll.poll());//1000
		
		System.out.println(ll);//[10, 20, 100, 30, 40, 50, true, 2.5, 2000, 80]
		
		System.out.println(ll.pop()); // 10 //[20, 100, 30, 40, 50, true, 2.5, 2000, 80]
		
		ll.remove(true);
		ll.remove(2.5f);
		
		ll.sort(null);
		System.out.println(ll); // [20, 30, 40, 50, 80, 100, 2000]
		
		ll.pop();
		System.out.println(ll); // [30, 40, 50, 80, 100, 2000]
		
		
		int sum=0;
		for (int i=0; i<ll.size(); i++) {
			sum += (int)ll.get(i);
		}
		System.out.println(sum); //2300
		
	}
}