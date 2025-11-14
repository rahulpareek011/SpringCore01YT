package services;

public class SpringBoot implements ICourse{
	public SpringBoot() {
		System.out.println("SpringBoot bean is created");
	}
	
	@Override
	public boolean getTheCourses(Double amount) {
		System.out.println("Spring course is purchased successfully and fees paid is "+ amount);
		return true;
	}
}
