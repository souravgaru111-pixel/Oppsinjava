package PraccticeEnc;

public class StudentDetails {
	public static void main(String[]args) {
		Student s=new Student();
		s.setRoll(-100);
		s.setDepartment("ECE");
		System.out.println("My roll:"+s.getRoll());
		System.out.println("My Department:"+s.getDepartment());
	}

}
