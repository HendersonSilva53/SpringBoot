package com.henderson.salary_java;


import com.henderson.salary_java.entities.Employee;
import com.henderson.salary_java.services.SalaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SalaryJavaApplication implements CommandLineRunner{

		@Autowired
		private SalaryService salaryService;



		public static void main(String[] args) {
			SpringApplication.run(SalaryJavaApplication.class, args);

		}
		@Override
		public void run(String... args)throws Exception{
			Employee employee = new Employee("Henderson", 4000.00);
			System.out.println(salaryService.netSalary(employee));
		}

	}