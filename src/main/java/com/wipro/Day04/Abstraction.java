package com.wipro.Day04;
class Author{
	private String name;
	private String email;
	private char gender;
	
	Author(String name,String email,char gender){
		this.name=name;
		this.email=email;
		this.gender=gender;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name=name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email=email;
	}
	public char getGender() {
		return gender;
	}
	public void setGender(char gender) {
		this.gender=gender;
	}
	public String toString() {
        return "Author[name=" + name + ", email=" + email + ", gender=" + gender + "]";
    }
}
class Book{
	private String name;
	private Author author;
	private double price;
	private int qtyInStocks;
	
	Book(String name,Author author,double price,int qtyInStocks){
		this.name=name;
		this.author=author;
		this.price=price;
		this.qtyInStocks=qtyInStocks;
	}
	public String getName() { return name; }
    public Author getAuthor() { return author; }
    public double getPrice() { return price; }
    public int getInStocks() { return qtyInStocks; }

    public void setPrice(double price) { this.price = price; }
    public void setQtyInStock(int qtyInStock) { this.qtyInStocks = qtyInStock; }

    // toString for easy printing
    @Override
    public String toString() {
        return "Book[name=" + name + ", " + author.toString() +
               ", price=" + price + ", qtyInStock=" + qtyInStocks + "]";
    }
}
public class Abstraction {
	public static void main(String[] args) {
        Author author = new Author("J.K. Rowling", "jkrowling@example.com", 'F');
        Book book = new Book("Harry Potter", author, 499.99, 100);
        System.out.println(book.toString());
	}
}
