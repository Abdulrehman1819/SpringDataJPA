package com.example.SpringJPA;

import com.example.SpringJPA.model.Student;
import com.example.SpringJPA.repo.StudentRepo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringJpaApplication {

	public static void main(String[] args) {

		ApplicationContext context=SpringApplication.run(SpringJpaApplication.class, args);
		StudentRepo repo=context.getBean(StudentRepo.class);
		Student s1=context.getBean(Student.class);
		Student s2=context.getBean(Student.class);
		Student s3=context.getBean(Student.class);
		s1.setMarks(20);
		s1.setName("AbdulRehman");
		s1.setRollNo(1);
		s2.setMarks(30);
		s2.setName("Munib");
		s2.setRollNo(2);
		s3.setName("Sohaib");
		s3.setRollNo(3);
		s3.setMarks(40);
//		repo.save(s1);
//		repo.save(s2);
//		repo.save(s3);
		System.out.println("All Students are"+repo.findAll());
		System.out.println("Student with name "+repo.findByName("AbdulRehman"));
	}

}
