package collection2;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class Test1 
{
 public static void main(String[] args) 
 {
	Student S1= new Student("sanika", 50);
	Student S2= new Student("priyanka", 60);
	
	Set s= new TreeSet();
	 s.add(S1);
	 s.add(S2);
	 System.out.println(s);
	 
	 
	 Student S3=new Student("riya", 52);
	 Student S4= new Student("komal", 63);
	 Student S5= new Student("pratik", 90);
	 Student S6= new Student("bob", 90);	 
	 
	 MarkComparator mc= new MarkComparator();
	 
	 Set s1=new TreeSet();
	 s1.add(S3);
	 s1.add(S4);
	 s1.add(S5);
	 s1.add(S6);
	 
	 System.out.println(s1);
	
}

}

 class MarkComparator implements Comparator<Student>
 
 {

	@Override
	public int compare(Student o1, Student o2) 
	{
		// TODO Auto-generated method stub
		return o1.getMarks()-o2.getMarks();
	}
	 
	 
 }
 
 
class Student implements Comparable<Student>
{
	private String name;
	private int marks;
	
	@Override
	public int compareTo(Student s) {
		// TODO Auto-generated method stub
		
		
		return marks-s.getMarks();
	}
	
	@Override
	public String toString() {
		return "Student [name=" + name + ", marks=" + marks + "]";
	}
	public Student(String name, int marks) {
		super();
		this.name = name;
		this.marks = marks;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
	 
}