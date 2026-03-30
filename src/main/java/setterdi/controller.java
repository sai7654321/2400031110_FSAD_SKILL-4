package setterdi;


import org.springframework.context.support.ClassPathXmlApplicationContext;

public class controller {
	public static void main(String[] args) {
		ClassPathXmlApplicationContext con=new ClassPathXmlApplicationContext("applicationContext.xml");
		System.out.println("DI setter DI");
		Student stu =(Student) con.getBean("studentbean");
		System.out.println(stu.toString());
		con.close();
		
	}

}