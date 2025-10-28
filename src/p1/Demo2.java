package p1;


public class Demo2 extends Demo {
	public void display() {
		a=10; // public
		b=20; // protected
		c=30; // default
		// d=40; // private
		System.out.println("A :"+a);
		System.out.println("B :"+b);
		System.out.println("C :"+c);
	}
}
