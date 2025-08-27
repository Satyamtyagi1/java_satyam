package kiet;

public class Satyam {
	
		
		    int RollNo;
		    public String Name;
		    protected String Department;
		    char Section;
		    static String collegeName="KIET"; //class variable

		    public Satyam(int RollNo,String Name,String Department,char Section)
		    {
		        this.RollNo=RollNo;
		        this.Name=Name;
		        this.Department=Department;
		        this.Section=Section;
		    }

		    public Satyam()
		    {
		        this.RollNo=1;
		        this.Name="Satyam";
		        this.Department="CSEAI";
		        this.Section='C';
		    }

		    public Satyam(Satyam obj)
		    {
		        this.RollNo=obj.RollNo;
		        this.Name=obj.Name;
		        this.Department=obj.Department;
		        this.Section=obj.Section;
		    }

		    public void studying(int no_of_hours){
		        System.out.println("The student is studying for "+no_of_hours+" hours");
		    }
		    public void displayInfo(){
		    	
		        System.out.println("The name of the student is "+Name+ " The college name is "+collegeName);
		        System.out.println("The department is "+Department+" and section is "+Section);
		    }
		    public void playing(){
		        System.out.println("Student is playing");
		    }
		    public void payfee() {
		    	System.out.println("The Student "+Name+" has submitted his tuition fee");
		    }
		    public static void main(String[] args){
		        Satyam student1=new Satyam(1,"Rachit","CSEAI",'C');//parameterized constructor
		        Satyam student2=new Satyam();//default constructor
		        Satyam student3=new Satyam(student1);
		        OnlineStudent rs=new OnlineStudent(1,"Priya","AIML",'G',"IDE","600");
		        rs.displayInfo();
		        rs.payfee();
		        Satyam.collegeName="IIT GUWAHATI";
		        student1.Department="AI";
		        student1.Name="Rohan";
		        student1.RollNo=1;
		        student1.Section='C';
		        //student1.displayInfo();
		        //student1.playing();
//		        student1.studying(6);
//		        student2.displayInfo();
//		        student2.studying(9);
//		        student3.displayInfo();
		        }
		    
}