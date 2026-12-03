package com.jsp;

import java.util.Iterator;
import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.jsp.entity.Student;
import com.jsp.repository.StudentDao;

@SpringBootApplication
public class S2StudentCrudApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext cac = SpringApplication.run(S2StudentCrudApplication.class, args);
		StudentDao dao = cac.getBean(StudentDao.class);
		System.out.println("Repo child class name is " + dao.getClass().getName());
		
//						INSERT
//		Student s = new Student();
//		s.setName("Swapnil");
//		s.setAge(23);
//		dao.save(s);
		
		
//						READ ONE DATA
//		Optional<Student> op = dao.findById(1);
//		Student std = op.get();
//		System.out.println(std);
			
		
//						READ ALL DATA
//		Iterable<Student> itr = dao.findAll();
//		Iterator<Student> i = itr.iterator();
//		while(i.hasNext()) {
//			System.out.println(i.next());
//		}
		
		
//						DELETE
//		dao.deleteById(1);
		
		
//						UPDATE
//		Student s1 = new Student();
//		s1.setId(1);
//		s1.setName("Suyog");
//		s1.setAge(24);
//		dao.save(s1);
//		System.out.println("Data updated");
		
		
	}

}
