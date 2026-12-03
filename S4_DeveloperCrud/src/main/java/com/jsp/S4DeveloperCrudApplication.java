package com.jsp;

import java.util.Iterator;
import java.util.Optional;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.jsp.entity.Developer;
import com.jsp.repository.DeveloperDao;

@SpringBootApplication
public class S4DeveloperCrudApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext cac = SpringApplication.run(S4DeveloperCrudApplication.class, args);
		DeveloperDao dao = cac.getBean(DeveloperDao.class);
		
		Scanner sc = new Scanner(System.in);
		Developer d = new Developer();
		
					//INSERT
//		System.out.print("Enter number of data you want to insert : ");
//		int n = sc.nextInt();
//		for(int i=0; i<n; i++) {
//			System.out.print("Enter Id : ");			
//			int id = sc.nextInt();
//			System.out.print("Enter Name : ");
//			sc.nextLine();
//			String name = sc.nextLine();
//			System.out.print("Enter Role : ");
//			String role = sc.nextLine();
//			System.out.print("Enter Experience : ");
//			int exp = sc.nextInt();
//			
//			d.setId(id);
//			d.setName(name);
//			d.setRole(role);
//			d.setExperience(exp);
//			dao.save(d);
//		}
//		System.out.println("Data Inserted...");
		
		
		
		
					//READ PARTICULAR DATA
//		System.out.print("Enter ID to display data : ");
//		int id = sc.nextInt();
//		Optional<Developer> op = dao.findById(id);
//		if(op.isPresent()) {
//			Developer read = op.get();
//			System.out.println(read);
//		}
//		else {
//			System.out.println("Given ID is not present\nEnter a valid ID");
//		}
		
		
				
					//READ
		Iterable itr = dao.findAll();
		Iterator i = itr.iterator();
		while(i.hasNext()) {
			System.out.println(i.next());
		}
		
		
		
					//UPDATE
//		System.out.print("Enter ID to update : ");
//		int id = sc.nextInt();
//		Optional<Developer> op = dao.findById(id);
//		if(op.isPresent()) {
//			System.out.print("Enter name : ");
//			sc.nextLine();
//			String name = sc.nextLine();
//			System.out.print("Enter new role : ");
//			String role = sc.nextLine();
//			System.out.print("Enter new experience : ");
//			int exp = sc.nextInt();
//			
//			d.setName(name);
//			d.setRole(role);
//			d.setExperience(exp);
//			dao.save(d);
//		}
//		System.out.println("Data Updated");
		
		
					//DELETE
//		System.out.print("Enter ID to delete data : ");
//		int id = sc.nextInt();
//		Optional<Developer> op = dao.findById(id);
//		if(op.isPresent()) {
//			dao.deleteById(id);
//		}
//		else {
//			System.out.println("Given ID is not present...");
//		}
		
		
		sc.close();
	}

}
