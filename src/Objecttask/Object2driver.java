package Objecttask;

public class Object2driver {
	public static void main(String[]args) {
		Object2 student1=new Object2();
		student1.rollno=101;
		student1.name="NAVIN";
		student1.age=21;
		student1.phone_no=8668152401l;
		
		System.out.println("Roll no:"+student1.rollno);
		System.out.println("Name:"+student1.name);
		System.out.println("Age:"+student1.age);
		System.out.println("phone no:"+student1.phone_no);
		
		
		Object2 student2=new Object2();
		student2.rollno=102;
		student2.name="Naveen";
		student2.age=21;
		student2.phone_no=9345776911l;
		
		
		System.out.println("Roll no:"+student2.rollno);
		System.out.println("Name:"+student2.name);
		System.out.println("Age:"+student2.age);
		System.out.println("phone no:"+student2.phone_no);
		
	}

}
