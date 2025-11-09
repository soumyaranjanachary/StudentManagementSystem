package in.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.example.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

}
