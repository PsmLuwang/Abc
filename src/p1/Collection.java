package p1;

import java.util.ArrayList;
import java.util.Iterator;

public class Collection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList al1=new ArrayList();
		
		al1.add(10);
		al1.add(20);
		al1.add(30);
		al1.add("Tom");
		System.out.println(al1);
		
		ArrayList al2=new ArrayList();
		al2.add(100);
		al2.add(200);
		System.out.println(al2);
		
		al1.add(al2); // [10, 20, 30, [100, 200]] /////////////
		System.out.println(al1);
		
		System.out.println(al1.remove("Tom")); // true
		System.out.println(al1.size());
		// [10, 20, 30, [100, 200]]
		System.out.println(al1.set(1, 5));
		System.out.println(al1); // [10, 5, 30, [100, 200]]
		
		// [{"name" : "tomba", "phone" : 12345678}, {"name" : "Chaoba","phone" : 98765423}]

		for (int i=0; i<al1.size(); i++) {
			System.out.println(al1.get(i)); 
		}
		// 10
		// 5
		// 30
		// [100, 200]
		System.out.println(al1.reversed());
		
		// List<Object> newList = new ArrayList<>(list.reversed());
	}

}
