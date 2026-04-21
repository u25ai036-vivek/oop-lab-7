package com.Lab7;

class Book
{
	int BookID;
	String Title,Author;
	Double price;
}
class Period extends Book
{
	String Periodly;
	
	Period(int BookID,String Title,String Author,Double price,String Periodly)
	{
		this.BookID=BookID;
		this.Title=Title;
		this.Author=Author;
		this.price=price;
		this.Periodly=Periodly;
	}
	
	public void NewPrice(double new_p)
	{
		this.price=new_p;
	}
	
	public void NewPeriod(String new_period)
	{
		this.Periodly=new_period;
	}
	
}

public class BookDetails {

	public static void main(String[] args) {
		
		Period b1=new Period(123,"Sandesh","kiran Desai",30.00,"daily");
		b1.NewPrice(35.00);
		b1.NewPeriod("Weekly");
		
		System.out.println("The updated Periodical Details are");
		System.out.println("BookID:"+b1.BookID);
		System.out.println("Book Title :"+b1.Title);
		System.out.println("Book Author:"+b1.Author);
		System.out.println("Book price is:"+b1.price);
		System.out.println("Book's period :"+b1.Periodly);
		
		
	}

}
