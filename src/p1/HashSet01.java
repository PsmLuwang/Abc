/* Collection
 1. ArrayList()
 2. LinkedList()
 3. ArrayDeque()
 4. PriorityQueue()
 5. TreeSet()
 6. HashMap()
 7. LinkedHashMap()
  */

package p1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

class HashSet01
{
	public static void main(String args[])
	{
		HashSet hs=new HashSet();
		
		hs.add(20); // hashcode = 1000%16 = 8
		hs.add(30); // hashcode = 1200
		hs.add(60); // hashcode = 500
		hs.add(100); // hashcode = 504// index 8=100
		hs.add(150);
		hs.add(40);
		hs.add(50);
		hs.add(-50);
		hs.add("String");
		hs.add(null);
		hs.add(600);
		hs.add(700);
		hs.add(800);
		hs.add(900);
		hs.add(1000);
		hs.add(1100);
		hs.add(1200);
		
		ArrayList arr=new ArrayList(hs);
		System.out.println(arr.get(3));
		
		System.out.println(hs);//[null, 800, 100, 900, 40, 1000, String, 1100, 1200, -50, 50, 20, 150, 600, 60, 700, 30]
	
	}
}
