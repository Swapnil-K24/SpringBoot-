package com.jsp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.jsp.dao.DeveloperDao;
import com.jsp.entity.Developer;

@SpringBootApplication
public class S7LombokApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext cac = SpringApplication.run(S7LombokApplication.class, args);
		DeveloperDao dao = cac.getBean(DeveloperDao.class);
		
		Developer d1 = new Developer(1, "Ritik", 65000);
		dao.save(d1);
		
	}
}