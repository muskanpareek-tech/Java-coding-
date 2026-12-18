//Attendance checker
import java.util.Scanner;
public class Main {
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter student name:");
String name=sc.nextLine();
System.out.print("Enter no. of classes held:");
int classesHeld=sc.nextInt();
if(classesHeld<=0)
{
System.out.println("invalid no. of classes");
}
else
{
System.out.print("Enter student attendance:");
int attendance=sc.nextInt();
if((attendance<0)||(attendance>classesHeld))
{
System.out.println("invalid attendance");
}
else
{
double attendance_percentage=((double)attendance /classesHeld)*100;
if(attendance_percentage>=75)
{
System.out.println();
System.out.printf("%s with %.2f %% attendance%n",name,attendance_percentage);
System.out.println(name+" is eligible for exams");	
}
else
{
System.out.println();
System.out.printf("%s with %.2f %% attendance%n",name,attendance_percentage);
System.out.println(name+" is not eligible for exams");
}	
}	
}
}
}