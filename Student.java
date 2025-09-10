public class Student{
	private String name;
	private String email;
	private double cgpa;
	
	public void setName(String name){
		this.name=name;
	}
	
	public void setEmail(String email){
		this.email=email;
	}
	
	public void setCgpa(double cgpa){
		this.cgpa=cgpa;
	}
	
	public String getName(){
		return name;
	}
	
	public String getEmail(){
		return email;
	}
	
	public double getCgpa(){
		return cgpa;
	}
	
	public void display(){
		System.out.println(getName());
		System.out.println(getEmail());
		System.out.println(getCgpa());
		
	}
}
	
		
	