package services;

public class TShapedSkills {
	private ICourse course;

//	public TShapedSkills(ICourse course) {//constructor when not using setter
//		super();
//		this.course = course;
//	}

	public TShapedSkills() {//constructor for using setter
		System.out.println("TShapedSkills bean is created");
	}

	public void setCourse(ICourse course) {
		System.out.println("TShapedSkills setter method called");
		this.course = course; //ICourse course = new Java() or SpringBoot() 
		//specific object method is only called 
	}
	
	public boolean buyTheCourse(double amount) {
		return course.getTheCourses(amount);//calls java method coz currently interface ICourse Holding java object
	
}
