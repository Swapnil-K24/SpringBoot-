package com.jsp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.jsp.dao.EmployeeDao;
import com.jsp.entity.Employee;

@SpringBootApplication
public class S8CustomGenerationApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext cac = SpringApplication.run(S8CustomGenerationApplication.class, args);
		EmployeeDao dao = cac.getBean(EmployeeDao.class);
		
		Employee e = new Employee();
		e.setDesignation("mumbai");
		dao.save(e);
	}

}
