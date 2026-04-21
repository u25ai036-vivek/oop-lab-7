package com.Lab7;


class Teacher 
{
	String name;
	int age;

 Teacher(String name, int age) 
 {
     this.name = name;
     this.age = age;
 }


 void displayTeacher() 
 {
     System.out.println("Name: " + name);
     System.out.println("Age: " + age);
 }
 
}


class Student extends Teacher {
	int rollNo;
	int marks;

 
 Student(String name, int age, int rollNo, int marks) 
 {
     super(name, age); // calling parent constructor
     this.rollNo = rollNo;
     this.marks = marks;
 }

 
 void displayStudent() 
 {
     displayTeacher(); // reuse parent method
     System.out.println("Roll No: " + rollNo);
     System.out.println("Marks: " + marks);
 }
 
}


public class ClassManager {
 public static void main(String[] args) {

     Student s = new Student("Vivek", 20, 101, 85);
     s.displayStudent();
     
     Teacher t=new Teacher("Amit Kumar",36);
     t.displayTeacher();
 }
}