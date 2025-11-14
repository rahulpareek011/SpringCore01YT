package services;

public class Java implements ICourse {
	
	public Java() {
		System.out.println("Java(class) Bean Created");
	}

	@Override
	public boolean getTheCourses(Double amount) {
		System.out.println("Java course is purchased successfully and fees paid is "+ amount);
		return true;
	}
}
