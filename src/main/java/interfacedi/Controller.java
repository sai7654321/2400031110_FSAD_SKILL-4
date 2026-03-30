package interfacedi;


import org.springframework.context.support.ClassPathXmlApplicationContext;



public class Controller {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ClassPathXmlApplicationContext con=new ClassPathXmlApplicationContext("applicationContext.xml");
		System.out.println("Interface DI");
		Traveller tra =(Traveller) con.getBean("travellerbean");
		tra.startjourney();
		con.close();
		

	}


}