package com.assignment.productmgmt.model;
import java.util.*;
public class Product implements Comparable<Product>  {
private int id;
private String name;
private double price;
private double rating;
private String category;

public Product(int id,String name,double price,double rating,String category) {
	
this.id=id;
this.name=name;
this.price=price;
this.rating=rating;
this.category=category;
}
public int getId()
{
	return id;
}
public String getName()
{
	return name;	
}
public double getprice()
{
	return price;	
}
public double getrating()

{
	return rating;	
}
public String getcategory()
{
	return category;
}

public String toString() {
    return "Product [id=" + id + ", name=" + name +
           ", price=" + price + ", rating=" + rating +
           ", category=" + category + "]";
}


public int hashCode()
{
	return id;
	
}
public boolean equals(Object obj)
{
	Product p=(Product)obj;
	return this.id==p.id;
}

public int compareTo(Product other) {
    return Double.compare(this.price, other.price);
}
}



