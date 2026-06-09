package com.firsthibernateapp.FirstApp;

import java.util.Scanner;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.firsthibernateapp.FirstApp.entity.User;

/**
 * Hello world!
 */
public class CreateUser {
	public static void main(String[] args) {

		Configuration hibernateConfiguration = new Configuration();
		System.out.println("1111111111");
		hibernateConfiguration.configure("User.cfg.xml");
		hibernateConfiguration.addAnnotatedClass(User.class);
		
		System.out.println("22222222222222");

		SessionFactory sessionFactory = hibernateConfiguration.buildSessionFactory();
		try (Session hibernateSession = sessionFactory.openSession(); Scanner sc = new Scanner(System.in);) {

			System.out.println("Enter username");
			String username = sc.nextLine();

			System.out.println("Enter password");
			String password = sc.nextLine();

			System.out.println("Enter enter name");
			String name = sc.nextLine();

			System.out.println("Enter email");
			String email = sc.nextLine();

			User objUser = new User(username, password, name, email);

			Transaction transaction = hibernateSession.beginTransaction();
			hibernateSession.persist(objUser);

			transaction.commit();
			System.out.println("Record Saved");

		} catch (HibernateException he) {
			he.printStackTrace();
		}

	}
}
