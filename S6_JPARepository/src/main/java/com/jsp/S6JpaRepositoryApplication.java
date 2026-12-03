package com.jsp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import com.jsp.dao.EmployeeDao;
import com.jsp.entity.Employee;

@SpringBootApplication
public class S6JpaRepositoryApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext cac = SpringApplication.run(S6JpaRepositoryApplication.class, args);
		EmployeeDao dao = cac.getBean(EmployeeDao.class);
		
		Employee e1 = new Employee("Ram", 55000, "Developer");
		Employee e2 = new Employee("Shyam", 50000, "Tester");
		Employee e3 = new Employee("Ganesh", 65000, "Teamlead");
		Employee e4 = new Employee("Jayesh", 75000, "Manager");
		Employee e5 = new Employee("Suresh", 70000, "Clerk");
		
//		dao.saveAll(Arrays.asList(e1,e2,e3,e4,e5));
		
//		List<Employee> list = new ArrayList<>();
//		list.add(e1);
//		list.add(e2);
//		list.add(e3);
//		list.add(e4);
//		list.add(e5);
//		dao.saveAll(list);
			
		
					//SORTING
//		Sort s1 = Sort.by("name").ascending();
//		List<Employee> l1 = dao.findAll(s1);
//		
////		l1.forEach(System.out::println);
//		l1.forEach(e->System.out.println(e));
//		
//		System.out.println("Data sort according to Name in ascending order");
		
		
		
//		Sort s2 = Sort.by("salary").descending();
//		List<Employee> l2 = dao.findAll(s2);
//		l2.forEach(System.out::println);
//		System.out.println("Data sort according to Salary in descending order");
//		
//		Sort unsorted = Sort.unsorted();
//		List<Employee> l3 = dao.findAll(unsorted);
//		l3.forEach(System.out::println);
//		System.out.println("UnSorted...");
		
		
		
						//Pagination
		int pageNo = 1;
		PageRequest pr = PageRequest.of(pageNo-1, 3);
		Page<Employee> p = dao.findAll(pr);
		
		List<Employee> content = p.getContent();
		for(Employee ele : content) {
			System.out.println(ele);
		}
		
//		p.forEach(e -> System.out.println(e));
		
	} 

}
