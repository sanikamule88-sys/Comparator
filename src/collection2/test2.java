package collection2;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class test2 
{

	
	public static void main(String[] args)
	{
		
		employee e1=new employee("priyanka", 4000);
		employee e2=new employee("ak", 5000);
		
		Set s=new TreeSet();
		s.add(e1);
		s.add(e2);
		
		System.out.println(s);
		
		employee e3=new employee("komal", 65000);
		employee e4= new employee("bob", 45000);
		 
		
		
		
		salComparator sc=new salComparator();
		
		Set s1=new TreeSet();
		s1.add(e3);
		s1.add(e4);
		 System.out.println(s1);
				
	}
}

class salComparator implements Comparator<employee>
{

	@Override
	public int compare(employee o1, employee o2) {
		// TODO Auto-generated method stub
		return  o1.getSal()-o2.getSal() ;
		
	}
	
}
class employee implements Comparable<employee>
{
	private String name;
	private int sal;
	
	
	
	@Override
	public int compareTo(employee s) {
		// TODO Auto-generated method stub
		return sal-s.getSal();
	}

	@Override
	public String toString() {
		return "employee [name=" + name + ", sal=" + sal + "]";
	}
	public employee(String name, int sal) {
		super();
		this.name = name;
		this.sal = sal;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getSal() {
		return sal;
	}
	public void setSal(int sal) {
		this.sal = sal;
	}
		
	
	
	
	
}