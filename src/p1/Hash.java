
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

class Hash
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
		System.out.println(ts.floor(40));//30
	}
}

