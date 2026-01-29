package com.example.demo.repositories;

import com.example.demo.models.StatusEnum;
import com.example.demo.models.Student;
import com.example.demo.models.Temat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TematRepository extends JpaRepository<Temat, Integer> {
    List<Temat> findByStatus(StatusEnum status);

    List<Temat> findByStudentZglaszajacy(Student student);

    List<Temat> findByStatusNotIn(List<StatusEnum> excludedStatuses);

    List<Temat> findByStudentZglaszajacyIsNotNullAndStatus(StatusEnum status);

}
