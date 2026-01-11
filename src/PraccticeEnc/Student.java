package PraccticeEnc;

public class Student {
private int roll;
private String department;
public void setRoll(int roll) {
	if(roll>0) {
	this.roll=roll;
	}
	else {
	System.out.println("Invaild Roll number");
	}
	
}
public int getRoll() {
	return roll;
	
}
public void setDepartment(String department) {
	this.department=department;
}
public String getDepartment() {
	return department;
}




}
