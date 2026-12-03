package com.jsp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.jsp.dao.FruitDao;
import com.jsp.entity.Fruit;

@SpringBootApplication
public class S11ProfileDemoApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext cac = SpringApplication.run(S11ProfileDemoApplication.class, args);
		FruitDao dao = cac.getBean(FruitDao.class);
		
		Fruit f = new Fruit("Watermelon", "Red");
		dao.save(f);
	}

}
