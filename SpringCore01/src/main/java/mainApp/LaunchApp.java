package mainApp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import services.TShapedSkills;

public class LaunchApp {
	public static void main(String[] args) {
		//i'll not creating any object i'll be using Ioc(inversion of control)
		//Entire control of object creation,management, dependency injection hand over to spring framework
		//and it take care of it using spring container
		
		//through configuration file we will tell spring framework which is target class and many information
		
		//now i want to spring create my object
		//you to activate ioc container
		//we have two container
		//Application context
		//bean factory
		
		//first application with xml approach
		ApplicationContext container = new ClassPathXmlApplicationContext("applicationconfig.xml");//activated the spring framework
		/*now i have to inform my spring framework using xml file that says what spring has to do
		that information is available there -> manually create config.xml file
		*/
		
		//now after creating or i can say giving obj. creation responsibility to spring framework inside 
		//applicationconfig.xml > bean he will create object to prove that i have given printing constructor to class
		//which will print after object creation
		
		TShapedSkills t = container.getBean(TShapedSkills.class);//now we don't create object it should handled by springFramework
		//look spring framework container give me a bean(object) for this class ->
		Boolean status = t.buyTheCourse(454.4);
		if(status)
			System.out.println("course purchased successfully");
		else
			System.out.println("course purchased failed");
	}	
}
