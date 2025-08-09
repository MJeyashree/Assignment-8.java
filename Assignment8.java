import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
//import java.util.Comparator;
import java.util.*;
/*   Day-8 Assignment Questions:
1. Illustrates with an example of using Singleton class.
2. Develop a Java program that illustrates the usage of the Comparator Interface.
3. Develop a Java program which illustrates the usage of Comparable Interface.
4. Get some strings through the command-line prompt and use an array to store and display them.
5. Write a program to illustrate the usage of clone() and find out what kind of copy it will make.
6. Develop a Java program to illustrate pass-by-value.
7. Develop a Java program to illustrate the usage of toString() method.
8. Write a Java program to demonstrate the concept of object cloning using the clone() method.
--->Create a class Student with fields like name, rollNo, and department.
--->Attempt to clone an object of this class using the clone() method.
--->Catch and handle the CloneNotSupportedException if thrown.
***Also find out and explain why the class must implement the Cloneable interface to avoid
CloneNotSupportedException.
-->Your program should clearly illustrate:
a. What happens if Cloneable is not implemented
b. How the error is resolved by implementing Cloneable    */

// 1.Illustrates with an example of using Singleton class.

class Attendance{
	private static Attendance register;
	private Attendance(){
		System.out.println("Attendance Register is Created");
	}
	public static Attendance getInstance(){
		if(register == null){
			register = new Attendance();
		}
		return register;
	}
	public void markAttendance(String studentName){
		System.out.println("Marked Present : " + studentName);
	}
}
class AttendanceMain{
	public static void main(String[] args){
		Attendance reg1 = Attendance.getInstance();
		Attendance reg2 = Attendance.getInstance();
		reg1.markAttendance("Jeya");
		reg2.markAttendance("Shree");
	    if(reg1 == reg2){
			System.out.println("Same Register Used by all Students");
	   }else{
		    System.out.println("Different Registers");
	   }
	}
}

/* OUTPUT 
Attendance Register is Created
Marked Present : Jeya
Marked Present : Shree
Same Register Used by all Students
*/

/* 2.Develop a Java program that illustrates the usage of the Comparator Interface. */

class StudentComparator{
	String name;
	double marks;
	public StudentComparator(String name,double marks){
		this.name=name;
		this.marks=marks;
	}
	public String toString(){
		return name + " - " + marks;
	}
}
class ComparatorMain{
	public static void main(String[] args){
		List<StudentComparator>list=new ArrayList<>();
		list.add(new StudentComparator("Jeya" , 98));
		list.add(new StudentComparator("Sindhu" , 95));
		list.add(new StudentComparator("Nandhu" ,96));
	    System.out.println("Before Sorted List : " + list);
		list.sort(Comparator.comparingDouble(s -> s.marks));
		System.out.println("Shorted by Marks : " + list);
		list.sort(Comparator.comparing(s -> s.name));
		System.out.println("Shorted by Name : " + list);
	}
}

/*     OUTPUT
Before Sorted List : [Jeya - 98.0, Sindhu - 95.0, Nandhu - 96.0]
Marks : [Sindhu - 95.0, Nandhu - 96.0, Jeya - 98.0]
Name : [Jeya - 98.0, Nandhu - 96.0, Sindhu - 95.0]    */

/*3. Develop a Java program which illustrates the usage of Comparable Interface.*/

class StudentsComparable implements Comparable<StudentsComparable>{
	int rollNum;
	String name;
	int marks;
	
	StudentsComparable(int rollNum,String name,int marks){
		this.rollNum=rollNum;
		this.name=name;
		this.marks=marks;
	}
	public int compareTo(StudentsComparable other){
		return this.marks - other.marks;
	}
	public String toString(){
		return rollNum + " " + name + " " + marks;
	}
}
class ComparableMain{
	public static void main(String[] args){
		List<StudentsComparable>list = new ArrayList<>();
		list.add(new StudentsComparable(101,"Jeya",87));
		list.add(new StudentsComparable(102,"Shree",93));
		list.add(new StudentsComparable(103,"Gowree",100));
		Collections.sort(list);
		System.out.println("Sorted Students by Marks : ");
		for(StudentsComparable s : list){
			System.out.println(s);
		}
	}
}

/*  OUTPUT 

101 Jeya 87
102 Shree 93
103 Gowree 100  */

/* 4. Get some strings through the command-line prompt and use an array to store and display them.*/

class CommandLine{
	public static void main(String[] args){
		System.out.println("Added Strings are : ");
		for(String str : args){
			System.out.println(str);
		}
	}
}

/*  OUTPUT
Added Strings are :
Hello
All,
Welcome
to
ZOHO
Corporations   */

/*5.Write a program to illustrate the usage of clone() and find out what kind of copy it will make.*/

class Student implements Cloneable {
    int rollNum;
    String name;
    Student(int rollNum, String name) {
        this.rollNum = rollNum;
        this.name = name;
    }
    public Object clone() throws CloneNotSupportedException {
        return super.clone(); 
    }
}
class CloneMain{
    public static void main(String[] args){
        try {
            Student s1 = new Student(101, "Jeya");
            Student s2 = (Student) s1.clone(); //cloning
            System.out.println("Original Object: " + s1.rollNum + " " + s1.name);
            System.out.println("Cloned Object : " + s2.rollNum + " " + s2.name);
        } catch (CloneNotSupportedException e) {
            e.getMessage();
        }
    }
}

/*  OUTPUT 
Original Object: 101 Jeya
Cloned Object : 101 Jeya
*/

/*6.Develop a Java program to illustrate pass-by-value.*/

class PassByValue{
    static void valChange(int num) {
        num = 50; //won't affect the original
    }
    public static void main(String[] args) {
        int x = 10;
        System.out.println("Before method calling: " + x);
        valChange(x);
        System.out.println("After method calling: " + x);
    }
}

/* Before method calling: 10
After method calling: 10  */

/*7.Develop a Java program to illustrate the usage of toString() method.*/

class ToString{
    String name;
    int age;
    ToString(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public String toString() {
        return "Employee's Name: " + name + ", Age: " + age;
    }
}
class ToStringMain{
    public static void main(String[] args) {
        ToString e1 = new ToString("Madhav" , 50);
        ToString e2 = new ToString("Lakshmy" , 46);
        System.out.println(e1);
        System.out.println(e2);
    }
}

/*   OUTPUT 
Employee's Name: Madhav, Age: 50
Employee's Name: Lakshmy, Age: 46

Without toString()
      ToString@2f92e0f4
	  ToString@28a418fc   */

/*8.Write a Java program to demonstrate the concept of object cloning using the clone() method.
--->Create a class Student with fields like name, rollNo, and department.
--->Attempt to clone an object of this class using the clone() method.
--->Catch and handle the CloneNotSupportedException if thrown.
***Also find out and explain why the class must implement the Cloneable interface to avoid
CloneNotSupportedException.
-->Your program should clearly illustrate:
a. What happens if Cloneable is not implemented
b. How the error is resolved by implementing Cloneable.*/

//a. What happens if Cloneable is not implemented.

/*class SchoolStudent{
    String name;
    int rollNum;
    String department;
    SchoolStudent(String name, int rollNo, String department) {
        this.name = name;
        this.rollNum = rollNum;
        this.department = department;
    }
}
class CloneNotImplement{
    public static void main(String[] args) {
        SchoolStudent s1 = new SchoolStudent("Jeya", 111, "CS");
        try {
            SchoolStudent s2 = (SchoolStudent) s1.clone();
            System.out.println("Cloned: " + s2.name);
        } catch (CloneNotSupportedException e) {
            System.out.println("Error: " + e);
        }
    }
}
clone() has protected access in Object
            SchoolStudent s2 = (SchoolStudent) s1.clone();   */

// b. How the error is resolved by implementing Cloneable.

class SchoolStudent {
    String name;
    int rollNum;
    String department;
    SchoolStudent(String name, int rollNo, String department) {
        this.name = name;
        this.rollNum = rollNo;
        this.department = department;
    }
    public Object clone() throws CloneNotSupportedException {
        return super.clone(); 
    }
}
class CloneImplement {
    public static void main(String[] args) {
        SchoolStudent s1 = new SchoolStudent("Jeya", 111, "CS");
        try {
            SchoolStudent s2 = (SchoolStudent) s1.clone();
            System.out.println("Cloned: " + s2.name);
        } catch (CloneNotSupportedException e) {
            System.out.println("Error: " + e);
        }
    }
}

/*          OUTPUT 
Error: java.lang.CloneNotSupportedException: SchoolStudent */