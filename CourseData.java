package com.Lab7;

class Course
{
	int Course_ID;
	String Description;
	Double duration,fees;
	
	Course(int cor_ID,String Desp,Double dur,Double fees)
	{
		this.Course_ID=cor_ID;
		this.Description=Desp;
		this.duration=dur;
		this.fees=fees;
	}
	
	void GetData()
	{
		System.out.println("Course ID:"+Course_ID);

		System.out.println("Course Description:"+Description);
		
		System.out.println("Duration of course:"+duration);

		System.out.println("Fees:"+fees);
		System.out.println();
	
	
	}
}


public class CourseData {

	public static void main(String[] args) {
		Course C_all[]=new Course[5];
		C_all[0]=new Course(135,"Maths",4.0,5000.00);
		C_all[1]=new Course(139,"Engineering Physics",2.0,1000.00);
		C_all[2]=new Course(140,"Object Oriented Programming",4.0,5400.00);
		C_all[3]=new Course(131,"DSA",1.5,5000.00);
		C_all[4]=new Course(170,"Indian Values",1.0,500.00);
		
		for(int i=0;i<5;i++)
		{
			C_all[i].GetData();
		}

	}

}
