package com.jsp;

import java.util.Iterator;
import java.util.Optional;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.jsp.entity.Teacher;
import com.jsp.repository.TeacherDao;

@SpringBootApplication
public class S2StudentCrud1Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext cac = SpringApplication.run(S2StudentCrud1Application.class, args);
		TeacherDao dao = cac.getBean(TeacherDao.class);
		System.out.println("Repository class " + dao.getClass().getName());
		
		Scanner sc = new Scanner(System.in);
					//INSERT
//		System.out.print("Enter number of record you want to insert : ");
//		int num = sc.nextInt();
//		Teacher t = new Teacher();
//		for(int i=1; i<=num; i++) {
//			System.out.print("Enter id : ");		
//			int id = sc.nextInt();
//			System.out.print("Enter name : ");
//			sc.nextLine();
//			String name = sc.nextLine();
//			System.out.print("Enter mobile : ");
//			long mobile = sc.nextLong();
//			System.out.print("Enter experience : ");
//			int exp = sc.nextInt();
//			
//			t.setId(id);
//			t.setName(name);
//			t.setMobile(mobile);
//			t.setExperience(exp);
//			dao.save(t);
//		}
//		System.out.println("Data inserted");
		
		
		
					//READ
//		System.out.print("Enter id to display the data : ");
//		int id = sc.nextInt();
//		Optional<Teacher> op = dao.findById(id);
//		if(op.isPresent()) {
//			Teacher t = op.get();
//			System.out.println(t);	
//		}
//		else {
//			System.out.println("Enter a valid ID");
//		}
		
			
					//READ ALL
		Iterable<Teacher> itr = dao.findAll();
		Iterator<Teacher> i = itr.iterator();
		while(i.hasNext()) {
			System.out.println(i.next());
		}

		
					//UPDATE
//		Teacher t = new Teacher();
//		System.out.print("Enter id to their data : ");
//		int id = sc.nextInt();
//		Optional<Teacher> op = dao.findById(id);
//		if(op.isPresent()) {
//			System.out.print("Enter new name : ");
//			String name = sc.nextLine();
//			System.out.print("Enter new number : ");
//			long mobile = sc.nextLong();
//			
//			t.setName(name);
//			t.setMobile(mobile);
//			dao.save(t);
//		}
//		else {
//			System.out.println("This ID is not present in database...\nEnter a valid ID...");
//		}
		
		
					//DELETE
//		System.out.print("Enter id to delete data : ");
//		int id = sc.nextInt();
//		dao.deleteById(id);
//		System.out.println("Data deleted...");
		
		
		sc.close();
	}
}
