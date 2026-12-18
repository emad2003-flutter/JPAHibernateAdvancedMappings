package com.luv2code.cruddemo.dao;

import com.luv2code.cruddemo.entity.*;
import org.springframework.stereotype.Component;

import java.util.List;


public interface AppDAO {
     void save(Instructor instructor);
     Instructor findInstructorById(int id);
     void deleteInstructorById(int id);
     InstructorDetail findInstructorDetailById(int id);
     void deleteInstructorDetail(int id);
     List<Course> findCoursesByInstructorId(int id);
     Instructor findInstructorByIdJoinFetch(int id);
     void update(Instructor instructor);
     void update(Course course);
     Course findCourseById(int id);
     void deleteCoursebyId(int id);
     void save(Course course);
     Course findCourseAndReviewsByCourseId(int id);
     Course findCourseAndStudentsByCourseId(int id);
     Student findStudentAndCoursesByStudentId(int id);
     void update(Student student);
     void deleteStudentById(int id);
}
