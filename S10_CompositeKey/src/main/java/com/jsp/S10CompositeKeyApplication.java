package com.jsp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.jsp.dao.StudentDao;
import com.jsp.entity.StudentCourse;
import com.jsp.entity.StudentCourseId;

@SpringBootApplication
public class S10CompositeKeyApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext cac = SpringApplication.run(S10CompositeKeyApplication.class, args);
		StudentDao dao = cac.getBean(StudentDao.class);
		
		StudentCourse s1 = new StudentCourse(new StudentCourseId("J2EE", "A8", 72, 90), 101);
		dao.save(s1);
	}

}

