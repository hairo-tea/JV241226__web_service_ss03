package ra.session03.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.session03.model.entity.Question;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findQuestionByExamId(Long examId);
}
