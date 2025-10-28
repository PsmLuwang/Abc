/* Collection
 1. ArrayList()
 2. ArrayDeque()
 3. LinkedList()
 4. TreeSet()
 5. HashMap()
 6. LinkedHashMap()
 7. PriorityQueue()
  */

// List - ArrayList, LinkedList - FIFO
// Queue - ArrayDeque, PriorityQueue - LIFO


package p1;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.PriorityQueue;

public class Queue
{
	public static void main(String args[])
	{		
		PriorityQueue pq=new PriorityQueue(Collections.reverseOrder());
		pq.add(30);//0
		pq.add(50);//1
		pq.add(100);//3
		pq.add(400);//4
		pq.add(300);//4
		pq.add(500);//4
		pq.add(600);//4
		System.out.println(pq);//[200, 100, 50, 30, 10]
		
		System.out.println();
		
		ArrayDeque ad=new ArrayDeque();
		ad.push(100);
		ad.push(200);
		ad.push(300);
		ad.push(400);
		System.out.println(ad);//[400, 300, 200, 100]
		
		ad.addFirst(25);
		System.out.println(ad);//[25, 400, 300, 200, 100]
		ad.add(500);
		System.out.println(ad);
		
		
		
		
	
	       
	}
}