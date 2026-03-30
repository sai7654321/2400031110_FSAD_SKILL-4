package constructordi;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Controller {

	@SuppressWarnings("hiding")
	public static <Faculty> void main(String[] args) {
		// TODO Auto-generated method stub
		ClassPathXmlApplicationContext con=new ClassPathXmlApplicationContext("applicationContext.xml");
		System.out.println("Constructor DI");
		@SuppressWarnings("unchecked")
		Faculty fac =(Faculty) con.getBean("facultybean");
		System.out.println(fac.toString());
		con.close();
		
	}
	
}    