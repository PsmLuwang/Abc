package p1;

import java.lang.foreign.AddressLayout;

// functional interface--> Lambda Expression

interface Calculator
{
	abstract public void add();
	abstract public void sub();
	
//	public static void screen() {
//		System.out.println();
//	}
}

interface Display
{
	abstract public void display();
}

class FullCalculator implements Calculator, Display
{
	public void add()
	{
		System.out.println("add");
	}
	
	public void sub()
	{
		System.out.println("sub");
	}
	
	public void display()
	{
		System.out.println("display");
	}
	
	
}


public class Interface1
{
	public static void main(String args[])
	{		
		FullCalculator cl=new FullCalculator();
	    
		cl.add();
		cl.sub();
		cl.display();
		
	}
}



