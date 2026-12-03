package com.jsp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.jsp.entity.Laptop;
import com.jsp.repository.LaptopDao;

@SpringBootApplication
public class S5LaptopApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext cac = SpringApplication.run(S5LaptopApplication.class, args);
		LaptopDao dao = cac.getBean(LaptopDao.class);
		
		Scanner sc = new Scanner(System.in);
		Laptop l = new Laptop();
		
						//saveAll() method
//		Laptop l1 = new Laptop();
//		l1.setId(1);
//		l1.setName("hp15s");
//		l1.setRam(8);
//		l1.setRom(512);
//		l1.setPrice(25000); 
//		
//		Laptop l2 = new Laptop();
//		l2.setId(2);
//		l2.setName("hp pavilion");
//		l2.setRam(12);
//		l2.setRom(256);
//		l2.setPrice(30000);
//		
//		List<Laptop> list = new ArrayList<>();
//		list.add(l1);
//		list.add(l2);
//		dao.saveAll(list);
		
		
						//count() method
//		long cnt = dao.count();
//		System.out.println(cnt);
		
		
						//existsById() method
//		boolean exists = dao.existsById(1);
//		System.out.println(exists);
						
						//deleteAll() method
//		dao.deleteAll();
//		System.out.println("Data Deleted...");
		
		
		
		
		
						//User Defined Methods
//		List<Laptop> f = dao.findByName("hp");
//		for(Laptop ele : f) 
//			System.out.println(ele);
					
//		List<Laptop> list = dao.findByPriceGreaterThan(30000);
//		for(Laptop ele : list) {
//			System.out.println(ele);
//		}
	
//		List<Laptop> list = dao.findByNameStartingWith('d');
//		for(Laptop ele : list) {
//			System.out.println(ele);
//		}
		
//		List<Laptop> list = dao.findByNameEndingWith('o');
//		for(Laptop ele : list) {
//			System.out.println(ele);
//		}
		
//		List<Laptop> list = dao.findByNameEquals("dell");
//		for(Laptop ele : list) {
//			System.out.println(ele);
//		}
		
//		List<Laptop> list = dao.findByNameIgnoreCase("DELL");
//		for(Laptop ele : list) {
//			System.out.println(ele);
//		}
		
//		List<Laptop> list = dao.findByNameLike("%a%");
//		for(Laptop ele : list) {
//			System.out.println(ele);
//		}
		
//		List<Laptop> list = dao.findByNameNotLike("%a%");
//		for(Laptop ele : list) {
//			System.out.println(ele);
//		}
		
//		List<Laptop> list = dao.findByPriceIsNull();
//		for(Laptop ele : list) {
//			System.out.println(ele);
//		}
		
//		List<Laptop> list = dao.findByPriceIsNotNull();
//		for(Laptop ele : list) {
//			System.out.println(ele);
//		}
		
		
		
		
		
		
		
		
		
					//INSERT
//		System.out.print("Enter number of data you want to insert : ");
//		int num = sc.nextInt();
//		for(int i=1; i<=num; i++) {
//			System.out.print("Enter name : ");
//			sc.nextLine();
//			String name = sc.nextLine();
//			System.out.print("Enter ram : ");
//			int ram = sc.nextInt();
//			System.out.print("Enter rom : ");
//			int rom = sc.nextInt();
//			System.out.print("Enter price : ");
//			double price = sc.nextDouble();
//			
//			l.setName(name);
//			l.setRam(ram);
//			l.setRom(rom);
//			l.setPrice(price);
//			dao.save(l);
//		}
//		System.out.println("Data Inserted..."); 
		
		
		
				//READ
//		System.out.print("Enter ID to display : ");
//		int id = sc.nextInt();
//		Optional<Laptop> op = dao.findById(id);
//		if(op.isPresent()) {
//			Laptop lap = op.get();
//			System.out.println(lap);
//		}
//		else {
//			System.out.println("Enter valid Id");
//		}
		
		
				//READ ALL DATA
//		Iterable<Laptop> itr = dao.findAll();
//		Iterator<Laptop> i = itr.iterator();
//		while(i.hasNext()) {
//			System.out.println(i.next());
//		}
		
		
				//UPDATE
//		System.out.print("Enter Id to update : ");
//		int id = sc.nextInt();
//		if(dao.existsById(id)) {
//			System.out.print("Enter new name : ");
//			sc.nextLine();
//			String name = sc.nextLine();
//			System.out.print("Enter new ram : ");
//			int ram = sc.nextInt();
//			System.out.print("Enter new rom : ");
//			int rom = sc.nextInt();
//			System.out.print("Enter new price : ");
//			double price = sc.nextDouble();
//			
//			l.setName(name);
//			l.setRam(ram);
//			l.setRom(rom);
//			l.setPrice(price);
//			dao.save(l);
//		}
		
				
				//DELETE
//		System.out.print("Enter id to delete : ");
//		int id = sc.nextInt();
//		if(dao.existsById(id)) {
//			dao.deleteById(id);
//		}
//		else {
//			System.out.println("ID not found");
//		}
		
		
	}
	
}
