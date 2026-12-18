package com.luv2code.cruddemo;

import com.luv2code.cruddemo.dao.AppDAO;
import com.luv2code.cruddemo.entity.*;
import org.hibernate.type.SpecialOneToOneType;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import javax.swing.plaf.basic.BasicOptionPaneUI;
import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.util.List;

@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CruddemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(AppDAO appDAO) {
		return runner -> {
			//createInstractor(appDAO);
			//findInstractor(appDAO);
			//deleteInstructr(appDAO);
			//findInstractorDetail(appDAO);
			//deleteInstructrDetail(appDAO);
			//createInstractorWithCources(appDAO);
			//findInstractorWithCouses(appDAO);
			//findCoursesForInstructor(appDAO);
			//findInstractorWithCousesJointFetch(appDAO);
			//updateInstructor(appDAO);
			//updateCourse(appDAO);
			//deleteCourse(appDAO);
			//createCourseWithReviews(appDAO);
			//retrieveCourseAndReviews(appDAO);
			//deleteCourseWithReviews(appDAO);
			//createCourseAndStudents(appDAO);
			//findCourseAndStudent(appDAO);
			//findStudentAndCourses(appDAO);
			//addMoreCoursesForStudent(appDAO);
			deleteStudent(appDAO);

		};
	}

	private void deleteStudent(AppDAO appDAO) {
		int id = 1;
		System.out.println("Deleting student with id " + id);
		appDAO.deleteStudentById(id);
		System.out.println("Deleted student with id " + id );
	}

	private void addMoreCoursesForStudent(AppDAO appDAO) {
		int id = 2;
		Student student = appDAO.findStudentAndCoursesByStudentId(id);

		// create more courses
		Course course1 = new Course("DSA");
		Course course2 = new Course("OOP");

		// add courses for student
		student.addCourse(course1);
		student.addCourse(course2);

		// update student
		appDAO.update(student);

		System.out.println("Updated student: " + student);
		System.out.println(student.getCourses());

	}

	private void findStudentAndCourses(AppDAO appDAO) {
		int id = 1;
		Student student = appDAO.findStudentAndCoursesByStudentId(id);

		System.out.println(student);
		System.out.println(student.getCourses());

		System.out.println("Done");
	}

	private void findCourseAndStudent(AppDAO appDAO) {
		int id = 10;
		Course course = appDAO.findCourseAndStudentsByCourseId(id);

		System.out.println(course);
		System.out.println(course.getStudents());

		System.out.println("Done!");
	}

	private void createCourseAndStudents(AppDAO appDAO) {
		// create a course
		Course course = new Course("OS");

		// create a students
		Student student1 = new Student("Emad","Mahgoub","emad@ex.com");
		Student student2 = new Student("Ahmed","Mohamed","ahmed@ex.com");
		Student student3 = new Student("San","Mark","san@ex.com");

		// add students to the course
		course.addStudent(student1);
		course.addStudent(student2);
		course.addStudent(student3);

		// save the course and associated students
		System.out.println("Saving the course: " + course);
		System.out.println("Associated students: " + course.getStudents());

		appDAO.save(course);

	}

	private void deleteCourseWithReviews(AppDAO appDAO) {
		int id = 10;
		System.out.println("Deleting course with id " + id);

		appDAO.deleteCoursebyId(id);
		System.out.println("Done!");
	}

	private void retrieveCourseAndReviews(AppDAO appDAO) {
		// retrieve the course
		int id = 10;
		Course course = appDAO.findCourseAndReviewsByCourseId(id);

		// print the course and reviews
		System.out.println(course);
		System.out.println(course.getReviews());
	}

	private void createCourseWithReviews(AppDAO appDAO) {
		// create a course
		Course tempCourse = new Course("Spring Boot");

		// add some reviews
		tempCourse.addReview(new Review("Great course ... I love it!"));
		tempCourse.addReview(new Review("Cool course, job well done."));
		tempCourse.addReview(new Review("what a dumb course, you are an idiot!"));

		// save the course ... and leverage the cascade all
		System.out.println("Saving the course");
		System.out.println(tempCourse);
		System.out.println(tempCourse.getReviews());

		appDAO.save(tempCourse);

		System.out.println("Done");
	}

	private void deleteCourse(AppDAO appDAO) {
		int id = 10;

		System.out.println("Delete Course by id " + id);
		appDAO.deleteCoursebyId(id);

		System.out.println("Done!");

	}


	private void updateCourse(AppDAO appDAO) {
		int id = 10;

		System.out.println("Finding course id: " + id);
		Course course = appDAO.findCourseById(id);

		System.out.println("Update the course id: " + id);
		course.setTitle("object oriented programming");

		appDAO.update(course);
		System.out.println("The updated course: " + course);

		System.out.println("Done");
	}

	private void updateInstructor(AppDAO appDAO) {
		int id = 1;

		System.out.println("Finding the instructor id: " + id);
		Instructor instructor = appDAO.findInstructorById(id);

		instructor.setFirstName("Ahmed");

		appDAO.update(instructor);
		System.out.println(instructor);

		System.out.println("Done!");

	}

	private void findInstractorWithCousesJointFetch(AppDAO appDAO) {
		int id = 1;

		System.out.println("Finding instructor with id: " + id);
		Instructor instructor = appDAO.findInstructorByIdJoinFetch(id);
		System.out.println("Instructor is : " + instructor);
		System.out.println("The associated courses: " + instructor.getCourses());
		System.out.println("Done!");

	}

	private void findCoursesForInstructor(AppDAO appDAO) {
		int id = 1;
		System.out.println("Finding instructor id: " + id);
		Instructor tempInstructor = appDAO.findInstructorById(id);
		System.out.println("Temp instructor: " + tempInstructor);
        List<Course> courses = appDAO.findCoursesByInstructorId(id);
		System.out.println("Courses: " + courses);
		System.out.println("Done");
	}

	private void findInstractorWithCouses(AppDAO appDAO) {
		int id = 1;
		System.out.println("Finding instructor id: " + id);
		Instructor tempInstructor = appDAO.findInstructorById(id);
		System.out.println("Temp instructor: " + tempInstructor);
		System.out.println("The associated course: " + tempInstructor.getCourses());
		System.out.println("Done");
	}

	private void createInstractorWithCources(AppDAO appDAO) {
		Instructor tempInstructor = new  Instructor(
				"Ahmed","Mahmoud","ahmed@example.com"
		);

		InstructorDetail tempInstructorDetail = new InstructorDetail(
				"https://www.youtube.com/channel/abc","programming"
		);

		tempInstructor.setInstructorDetail(tempInstructorDetail);

		Course course1 = new Course("DSA");
		Course course2 = new Course("Design patterns");

		tempInstructor.addCourse(course1);
		tempInstructor.addCourse(course2);

		System.out.println("Saving Instructor: " + tempInstructor);

		appDAO.save(tempInstructor);

		System.out.println("Done");


	}

	private void deleteInstructrDetail(AppDAO appDAO) {
		int id = 4;
		appDAO.deleteInstructorDetail(id);
		System.out.println("InstructorDetail deleted");
	}

	private void findInstractorDetail(AppDAO appDAO) {
		int id = 2;
		InstructorDetail instructorDetail = appDAO.findInstructorDetailById(id);
		System.out.println("The temp instructorDetail is : " + instructorDetail);
		System.out.println("The associated instructor is : " + instructorDetail.getInstructor());
	}

	private void deleteInstructr(AppDAO appDAO) {
		int id = 1;
		appDAO.deleteInstructorById(id);
		System.out.println("Instructor deleted");
	}

	private void findInstractor(AppDAO appDAO)
	{
		int id =4 ;
		System.out.println("Instructor id : " + id);
		Instructor tempInstructor = appDAO.findInstructorById(id);
		System.out.println("TempInstructor: " + tempInstructor);
		System.out.println("The associated instructorDetails only: " + tempInstructor.getInstructorDetail());
	}

	private void createInstractor(AppDAO appDAO) {

		Instructor tempInstructor = new  Instructor(
				"Ahmed","Mahmoud","ahmed@example.com"
		);

		InstructorDetail tempInstructorDetail = new InstructorDetail(
				"https://www.youtube.com/channel/abc","programming"
		);

		tempInstructor.setInstructorDetail(tempInstructorDetail);

		System.out.println("Saving Instructor: " + tempInstructor);

		appDAO.save(tempInstructor);

		System.out.println("Done");


	}
}
