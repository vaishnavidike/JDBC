package com.linkcode.jdbc.productInventory;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {
	
	static Scanner sc=new Scanner(System.in);
	static ProductInventory inventory = new ProductInventory();
	
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		boolean flag=true;
		while(flag) {
			
		
		System.out.println("--------Product Inventory----------");
		System.out.println("1.Add Product");
		System.out.println("2.Search Product");
		System.out.println("3.Update Product");
		System.out.println("4.Remove Product");
		System.out.println("5.Display All product");
		System.out.println("6.Exit");
		
		int ch=sc.nextInt();
		switch(ch) {
		case 1->{
			System.out.println("Enter pid:");
			int id=sc.nextInt();
			System.out.println("Enter Product name:");
			String pname=sc.next();
			System.out.println("Enter Product Price:");
			double price=sc.nextDouble();
			System.out.println("Enter Quantity:");
			int qn=sc.nextInt();
			inventory.addProduct(new Product(id, pname, price, qn));
		}
		case 2->{
			System.out.println("Enter pid:");
			int id=sc.nextInt();
			inventory.searchProduct(id);
		}
		case 3->{
			System.out.println("Enter pid:");
			int id=sc.nextInt();
			inventory.searchProduct(id);
			System.out.println("1.Product name");
			System.out.println("2.Product Price");
			System.out.println("3.Product Quantity");
			System.out.println("Enter your choice:");
			int ch1=sc.nextInt();
			String query="";
			switch(ch1) {
			case 1->{
				System.out.println("Enter new pname:");
				String pname = sc.next();
				query="update product set pname="+pname+"where pid=?";
				inventory.updateProduct(id,query);
			}
			
			case 2->{
				System.out.println("Enter new price:");
				double price = sc.nextDouble();
				query="update product set price="+price+"where pid=?";
				inventory.updateProduct(id,query);
			}
			case 3->{
				System.out.println("Enetr new quantity:");
                int qn=sc.nextInt();
				query="update product set qn="+qn+"where pid=?";
				inventory.updateProduct(id,query);
			}
			
			}
			
			
		}
		case 4 -> {
	    System.out.println("Enter Product ID to delete:");
	    int id = sc.nextInt();

	    inventory.deleteProduct(id);
	}
		case 5->inventory.displayProducts();
		case 6->flag=false;
		default ->System.out.println("Invalid choice");
		
		}
		}
	}

}
