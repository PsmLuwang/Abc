/* Collection
 1. ArrayList()
 2. ArrayDeque()
 3. LinkedList()
 4. TreeSet()
 5. HashMap()
 6. LinkedHashMap()
 7. PriorityQueue()
  */

package p1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.TreeSet;



class Tree
{
	public static void main(String args[])
	{
		/*
		ArrayList al=new ArrayList();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(10);
		System.out.println(al);//[10, 20, 30, 10]
		
		*/
		
		TreeSet ts=new TreeSet(Comparator.reverseOrder());
		ts.add(100);
		ts.add(50);
		ts.add(30);
		ts.add(60);
		ts.add(20);
		ts.add(120);
		ts.add(150);
		ts.add(110);
		ts.add(50);
		System.out.println(ts);//[150, 120, 110, 100, 60, 50, 30, 20]
		
		System.out.println(ts.ceiling(30));//30
		System.out.println(ts.ceiling(40));//50
		System.out.println(ts.higher(30));//50
		System.out.println(ts.higher(70));//100
		System.out.println(ts.headSet(30));//20
		System.out.println(ts.headSet(70));//[20, 30, 50, 60]
		System.out.println(ts.tailSet(40));//[50, 60, 100, 110, 120, 150]
		System.out.println(ts.tailSet(60));//[60, 100, 110, 120, 150]
		System.out.println(ts.lower(60));//50
		System.out.println(ts.floor(50));//50
		System.out.println(ts.floor(40)); //50
		System.out.println(ts.pollFirst()); //150
		System.out.println(ts.pollLast()); //20
		System.out.println(ts.getFirst()); //120
		System.out.println(ts.getLast()); //30
		
		System.out.println();
		ArrayList arr=new ArrayList(ts);
	
		for (int i=0; i<arr.size(); i++) {
			System.out.println(arr.get(i));
		}
		
		int x = 504%16;
	
        
		System.out.println(x); //30

// hashSet.size() == 16;
		
		
		
		
	}
}