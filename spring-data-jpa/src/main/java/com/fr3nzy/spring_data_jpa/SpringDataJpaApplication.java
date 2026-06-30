package com.fr3nzy.spring_data_jpa;

import com.fr3nzy.spring_data_jpa.model.Student;
import com.fr3nzy.spring_data_jpa.repo.StudentRepo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.Optional;

@SpringBootApplication
public class SpringDataJpaApplication {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(SpringDataJpaApplication.class, args);

		StudentRepo repo = context.getBean(StudentRepo.class);
//
//		Student s1 = context.getBean(Student.class);
//		Student s2 = context.getBean(Student.class);
		Student s3 = context.getBean(Student.class);
//
//		s1.setRollNo(101);
//		s1.setName("Amit");
//		s1.setMarks(98);
//
//		s2.setRollNo(102);
//		s2.setName("Soumya");
//		s2.setMarks(92);
//
		s3.setRollNo(103);
		s3.setName("Shivang");
		s3.setMarks(85);

//		repo.save(s2);
//		repo.save(s3);

//		System.out.println(repo.findAll());

//		System.out.println(repo.findById(102));
//		gives result as optional

//		Optional<Student> s = repo.findById(104);
//		System.out.println(s.orElse(new Student()));

//		System.out.println(repo.findByName("Soumya"));
//		System.out.println(repo.findByMarksGreaterThan(72));

//		repo.save(s1);
		repo.delete(s3);

	}

}
