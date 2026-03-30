package constructordi;

public class Faculty {
private int id;
private String name;
private String gender;
private int age;
private double salary;
private String contact;


public Faculty(int id, String name, String gender, int age, double salary, String contact) {
	
	this.id = id;
	this.name = name;
	this.gender = gender;
	this.age = age;
	this.salary = salary;
	this.contact = contact;
}


@Override
public String toString() {
	return "Faculty [id=" + id + ", name=" + name + ", gender=" + gender + ", age=" + age + ", salary=" + salary
			+ ", contact=" + contact + "]";
}
 

}