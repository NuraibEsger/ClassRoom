package az.idtech.classroom.dao.repositories;

import az.idtech.classroom.dao.entities.Course;
import az.idtech.classroom.dao.entities.Student;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByName(@Param("name") String name);
    @EntityGraph(attributePaths = {"courses"})
    List<Student> findAll();
}
