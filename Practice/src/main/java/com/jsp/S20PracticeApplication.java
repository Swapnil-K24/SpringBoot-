package com.jsp;

import java.util.Iterator;
import java.util.Optional;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import com.jsp.config.MyConfiguration;
import com.jsp.dao.EmployeeDao;
import com.jsp.entity.Employee;

@SpringBootApplication
public class S20PracticeApplication {

	private final MyConfiguration myConfiguration;

	S20PracticeApplication(MyConfiguration myConfiguration) {
		this.myConfiguration = myConfiguration;
	}

	public static void main(String[] args) {
		ConfigurableApplicationContext cac = SpringApplication.run(S20PracticeApplication.class, args);
		EmployeeDao dao = cac.getBean(EmployeeDao.class);

		Scanner sc = new Scanner(System.in);
		Employee e = new Employee();

		while (true) {
			System.out.println("1. Insert");
			System.out.println("2. Update");
			System.out.println("3. Delete");
			System.out.println("4. Read");

			System.out.println();
			System.out.print("Enter your choice : ");
			int choice = sc.nextInt();

			switch (choice) {
			case 1: {
				System.out.print("Enter number of data you want to insert : ");
				int n = sc.nextInt();

				for (int i = 0; i < n; i++) {
					System.out.print("Enter id : ");
					String id = sc.next();
					System.out.print("Enter name : ");
					String name = sc.next();
					System.out.print("Enter age : ");
					int age = sc.nextInt();

					e.setId(id);
					e.setName(name);
					e.setAge(age);
					dao.save(e);
				}
				System.out.println("Data inserted...");
				break;
			}

			case 2: {
				System.out.print("Enter id to update the data : ");
				String id = sc.next();

				Optional<Employee> op = dao.findById(id);
				if (op.isPresent()) {
					System.out.print("Enter new name : ");
					String name = sc.next();
					System.out.print("Enter new age : ");
					int age = sc.nextInt();

					e.setName(name);
					e.setAge(age);
					dao.save(e);
					System.out.println("Data updated...");
				} else {
					System.out.println("Wrong credentials...");
				}
				break;
			}
			case 3: {
				System.out.print("Enter id to delete the data : ");
				String id = sc.next();
				Optional<Employee> op = dao.findById(id);
				if (op.isPresent()) {
					dao.deleteById(id);
					System.out.println("Data deleted...");
				} else {
					System.out.println("Data not exists..");
				}
				break;
			}
			case 4: {
				System.out.println("1. Read particular data");
				System.out.println("2. Read all data");
				int ch = sc.nextInt();
				switch (ch) {
				case 1: {
					System.out.print("Enter id to read the data : ");
					String id = sc.next();

					Optional<Employee> op = dao.findById(id);
					if (op.isPresent()) {
						Employee e1 = op.get();
						System.out.println(e1);
					} else {
						System.out.println("Not exists");
					}
					break;
				}
				case 2: {
					Iterable<Employee> itr = dao.findAll();
					Iterator<Employee> i = itr.iterator();
					while (i.hasNext()) {
						System.out.println(i.next());
					}
					break;
				}
				default: {
					System.out.println("Enter valid option");
					break;
				}
				}
				break;
			}
			default: {
				System.out.println("Enter valid option...");
				break;
			}
			}
		}

	}

}
