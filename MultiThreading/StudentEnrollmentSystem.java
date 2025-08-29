package MultiThreading;

class Course {
	private int courseId;
	private String courseName;
	private double courseFee;

	public Course(int courseId, String courseName, double courseFee) {
		super();
		this.courseId = courseId;
		this.courseName = courseName;
		this.courseFee = courseFee;
	}

	public int getCourseId() {
		return courseId;
	}

	public String getCourseName() {
		return courseName;
	}

	public double getCourseFee() {
		return courseFee;
	}

	@Override
	public String toString() {
		return "Course [courseId=" + courseId + ", courseName=" + courseName + ", courseFee=" + courseFee + "]";
	}

}

class Offer 
{
  private String offerText;

	public Offer(String offerText) {
		super();
		this.offerText = offerText;
	}

	public String getOfferText() {
		return offerText;
	}
  
	
  
}



class EducationInstitute 
{
  private Course  courses[];
  private Offer offers[];
  private int count;
  
	public EducationInstitute(Course[] courses, Offer[] offers) {
		super();
		this.courses = courses;
		this.offers = offers;
	}
		
	
	
	public Course[] getCourses() {   
		return courses;
	}




	public Offer[] getOffers() {
		return offers;
	}




	public int getCount() {
		return count;
	}


	public void enrollStudentInCourse(int courseId, String studentName)
	{
		for(int i=0; i<courses.length; i++)
		{
			if(courseId == courses[i].getCourseId())
			{
				System.out.println(studentName +" enrolled in : "+courses[i].getCourseName());
			}
		}
	}
  
}

class Student 
{ 
  private String name;
  private EducationInstitute educationInstitute;
  
  
  public Student(String name, EducationInstitute educationInstitute) {
	super();
	this.name = name;
	this.educationInstitute = educationInstitute;
}

  public void viewCoursesAndFees()
  {
	 Course[] courses = educationInstitute.getCourses(); 
	 
	 for(Course course : courses)
	 {
		 System.out.println(course.getCourseId()+" : "+course.getCourseName()+" : "+course.getCourseFee());
	 }
  }
  
  public void viewOffers()
  {
	  Offer[] offers = educationInstitute.getOffers();
	  for(Offer offer : offers)
	  {
		  System.out.println(offer.getOfferText());
	  }
  }
  
  public void enrollInCourse(int courseId)
  {
	  educationInstitute.enrollStudentInCourse(courseId, name);
  }
}

public class StudentEnrollmentSystem {
	

		public static void main(String[] args) throws InterruptedException 
		{
			Course [] course = {new Course(1, "Java", 29000),new Course(2, ".Net", 25000), new Course(3, "Python", 27000)};
			Offer [] offer = {new Offer("Special discount: Get 20% off on all courses!"), new Offer("Limited time offer: Enroll in any two courses and get one course free!")};
			EducationInstitute ei = new EducationInstitute(course, offer);
			
			Student john = new Student("John",ei);
			Student alice = new Student("Alice",ei);
			
			Thread t1 = new Thread()
					{
				      @Override
				      public void run()
				      {
				    	  System.out.println("Available Courses and Fees :");
					    	 john.viewCoursesAndFees();
					    	 System.out.println("Available Offers :");
					    	 john.viewOffers();
					    	 john.enrollInCourse(1);
					    	 
				    	 
				      }
					};
					
			
			
			
			Thread t2 = new Thread()
			{
		      @Override
		      public void run()
		      {
		    	 System.out.println("Available Courses and Fees :");
			     alice.viewCoursesAndFees();
			     System.out.println("Available Offers :");
			     alice.viewOffers();
		    	 alice.enrollInCourse(3);
		    	 
		    	 
		      }
			};
			t1.start();
			t1.join();
			System.out.println(".....................");
			System.out.println();
	        t2.start();	
		}
	}
