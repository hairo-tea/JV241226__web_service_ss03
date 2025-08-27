package ra.session03.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.session03.model.entity.Answer;

import java.util.List;

public interface AnswerRepository extends JpaRepository<Answer, Long> {
    List<Answer> findByQuestion_Id(Long questionId);
}
