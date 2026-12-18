# JPA and Hibernate Advanced Mappings

A small Spring Boot command-line project for exploring JPA entity relationships with Hibernate. The examples use an instructor/course domain and include one-to-one, one-to-many, and many-to-many mappings, plus DAO operations and JPQL fetch joins.

## Concepts demonstrated

- **One-to-one:** `Instructor` owns the relationship to `InstructorDetail` through `instructor_detail_id`; `InstructorDetail` refers back with `mappedBy`.
- **One-to-many / many-to-one:** An `Instructor` has courses, while each `Course` has an instructor. `Instructor.addCourse` keeps both sides of the association in sync.
- **One-to-many with a join column:** A `Course` has `Review` entries associated through `course_id`.
- **Many-to-many:** Courses and students share the `course_student` join table. `Course` owns the join table and `Student` maps the inverse side.
- **Cascade and fetch settings:** The mappings specify cascade operations and use lazy loading for collection relationships.
- **Persistence and queries:** `AppDAOImpl` uses `EntityManager` for persistence, lookup, updates, deletes, and JPQL queries. Several methods use `JOIN FETCH` to load related entities with the requested entity.
- **Relationship management:** Convenience methods such as `Instructor.addCourse`, `Student.addCourse`, and `Course.addStudent` demonstrate maintaining both sides of bidirectional associations.

## Technology stack

- Java 25 (as configured in `pom.xml`)
- Spring Boot 4.2.0
- Spring Data JPA / Jakarta Persistence and Hibernate
- MySQL Connector/J
- Maven Wrapper

## Project structure

```text
src/
├── main/
│   ├── java/com/luv2code/cruddemo/
│   │   ├── CruddemoApplication.java   # Spring Boot entry point and example runner
│   │   ├── dao/                       # AppDAO and EntityManager-based implementation
│   │   └── entity/                    # JPA entities and relationship mappings
│   └── resources/
│       └── application.properties     # MySQL connection and SQL logging settings
└── test/                              # Spring Boot application context test
```

### Entity and DAO files

| File | Role |
| --- | --- |
| `Instructor.java` | Instructor details, courses, and its instructor detail |
| `InstructorDetail.java` | YouTube channel and hobby; inverse side of the one-to-one mapping |
| `Course.java` | Course title, instructor, reviews, and students |
| `Review.java` | Comment attached to a course |
| `Student.java` | Student details and the inverse course association |
| `AppDAO.java` / `AppDAOImpl.java` | Persistence operations and JPQL examples using `EntityManager` |

## Database schema

The entity mappings use the following tables and relationships:

```text
instructor_detail 1 ─── 0..1 instructor 1 ─── * course 1 ─── * review
                                                    *
                                                    │
                                             course_student
                                                    │
                                                    *
                                                  student
```

`course_student` is the join table for the many-to-many relationship between courses and students. The foreign key from `instructor` to `instructor_detail` is stored in `instructor.instructor_detail_id`; course ownership is stored in `course.instructor_id`; and each review's course reference is stored in `review.course_id`.

The following MySQL DDL is a reference schema matching the entity fields and join-column names. The Java entities do not specify column lengths, nullability, or a database uniqueness constraint for the one-to-one join column, so those constraints are explicit schema choices here; adjust them if your existing database uses different rules.

```sql
CREATE TABLE instructor_detail (
    id INT NOT NULL AUTO_INCREMENT,
    youtube_channel VARCHAR(255),
    hobby VARCHAR(255),
    PRIMARY KEY (id)
);

CREATE TABLE instructor (
    id INT NOT NULL AUTO_INCREMENT,
    first_name VARCHAR(255),
    last_name VARCHAR(255),
    email VARCHAR(255),
    instructor_detail_id INT,
    PRIMARY KEY (id),
    UNIQUE KEY uk_instructor_detail (instructor_detail_id),
    CONSTRAINT fk_instructor_detail
        FOREIGN KEY (instructor_detail_id) REFERENCES instructor_detail (id)
);

CREATE TABLE course (
    id INT NOT NULL AUTO_INCREMENT,
    title VARCHAR(255),
    instructor_id INT,
    PRIMARY KEY (id),
    CONSTRAINT fk_course_instructor
        FOREIGN KEY (instructor_id) REFERENCES instructor (id)
);

CREATE TABLE review (
    id INT NOT NULL AUTO_INCREMENT,
    comment VARCHAR(255),
    course_id INT,
    PRIMARY KEY (id),
    CONSTRAINT fk_review_course
        FOREIGN KEY (course_id) REFERENCES course (id)
);

CREATE TABLE student (
    id INT NOT NULL AUTO_INCREMENT,
    first_name VARCHAR(255),
    last_name VARCHAR(255),
    email VARCHAR(255),
    PRIMARY KEY (id)
);

CREATE TABLE course_student (
    course_id INT NOT NULL,
    student_id INT NOT NULL,
    PRIMARY KEY (course_id, student_id),
    CONSTRAINT fk_course_student_course
        FOREIGN KEY (course_id) REFERENCES course (id),
    CONSTRAINT fk_course_student_student
        FOREIGN KEY (student_id) REFERENCES student (id)
);
```

## Requirements

- JDK 25
- MySQL Server

The Maven Wrapper downloads and runs the Maven version declared in `.mvn/wrapper/maven-wrapper.properties`.

## Configure and run

1. Clone the repository and enter its directory:

   ```bash
   git clone https://github.com/emad2003-flutter/JPAHibernateAdvancedMappings.git
   cd JPAHibernateAdvancedMappings
   ```

2. Create a MySQL database named `hb-05-many-to-many` and a MySQL user that has access to it. The checked-in `application.properties` currently points to `localhost:3306/hb-05-many-to-many` with username and password `springstudent`. Update those settings for your local MySQL installation before running.

   The project does not include schema migration scripts or sample database data. Ensure the tables expected by the entities exist: `instructor`, `instructor_detail`, `course`, `review`, `student`, and the `course_student` join table. The mappings identify foreign-key columns including `instructor.instructor_detail_id`, `course.instructor_id`, and `review.course_id`.

3. Run the application with the wrapper:

   ```bash
   # macOS / Linux
   ./mvnw spring-boot:run

   # Windows PowerShell
   .\mvnw.cmd spring-boot:run
   ```

The application is a `CommandLineRunner`, not a web server. In the current source, the runner calls `deleteStudent(appDAO)` and targets student ID `1`. Review `CruddemoApplication.java` and change the active example before starting the application against data you want to preserve. The other example calls are present but commented out.

To compile/package without starting the runner:

```bash
./mvnw package
```

On Windows, use `.\mvnw.cmd package`.

## Learning outcomes

After exploring the examples, you can trace how JPA annotations define owning and inverse sides, how foreign keys and join tables represent associations, how cascade choices affect persistence operations, and how JPQL fetch joins load related data. You can also follow how a DAO applies these mappings through `EntityManager` operations.

## Notes

- SQL statement and JDBC bind logging are enabled in `application.properties`.
- The project is an educational persistence example; it does not define a REST API or a separate service layer.
