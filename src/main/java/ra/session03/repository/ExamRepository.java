package ra.session03.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.session03.model.entity.Exam;

public interface ExamRepository extends JpaRepository<Exam, Long> {
}
