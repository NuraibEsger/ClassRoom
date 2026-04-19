package az.idtech.classroom.service;

import az.idtech.classroom.dao.entities.Student;
import az.idtech.classroom.dao.repositories.StudentRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {
    private StudentRepository studentRepository;
    private EntityManager entityManager;

    public List<Student> findStudentMoreThan20() {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Student> cq = cb.createQuery(Student.class);
        Root<Student> root = cq.from(Student.class);
        cq.select(root).where(cb.gt(root.get("id"), 20));
        TypedQuery<Student> query = entityManager.createQuery(cq);
        return query.getResultList();
    }
}
