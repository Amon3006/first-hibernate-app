package com.firsthibernateapp.FirstApp;

import java.util.Scanner;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.firsthibernateapp.FirstApp.entity.Category;

public class CreateCategory {

	public static void main(String[] args) {
		Configuration hibernateConfiguration = new Configuration();
		hibernateConfiguration.configure("Category.cfg.xml");
		hibernateConfiguration.addAnnotatedClass(Category.class);
		SessionFactory hibernateSession = hibernateConfiguration.buildSessionFactory();
		try(Session session = hibernateSession.openSession(); Scanner sc = new Scanner(System.in);){
			System.out.println("Enter category Id");
			int categoryId = sc.nextInt();

			System.out.println("Enter Category Name");
			String categoryName = sc.nextLine();

			System.out.println("Enter enter Description");
			String categoryDescription = sc.nextLine();

			System.out.println("Enter image url");
			String categoryImgUrl = sc.nextLine();
			
			Category category = new Category(categoryId,categoryName,categoryDescription,categoryImgUrl);
			Transaction transaction = session.beginTransaction();
			session.persist(category);
			transaction.commit();
			
		}
		catch(HibernateException he) {
			he.printStackTrace();
		}
		

	}

}
