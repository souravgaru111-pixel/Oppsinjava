package encapsulation;

public class Teacher {
	public static void main(String[]args) {
		Student s=new Student();
		s.setName("Sourav");
		s.setmarks("90");
		System.out.println("My name is:"+s.getName());
		System.out.println("My Marks is: "+s.getmarks()+" Out of 100");
	}

}
