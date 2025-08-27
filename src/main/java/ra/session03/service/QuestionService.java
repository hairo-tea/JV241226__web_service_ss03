package ra.session03.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.session03.model.entity.Exam;
import ra.session03.model.entity.Question;
import ra.session03.repository.ExamRepository;
import ra.session03.repository.QuestionRepository;

import java.util.List;

@Service
public class QuestionService {
    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private ExamService examService;

    public List<Question> getQuestionByExamId(long examId) {
        return questionRepository.findQuestionByExamId(examId);
    }
   public Question saveQuestion(Question question, long examId) {
        Exam exam = examService.getExamById(examId);
        question.setExam(exam);
        question.setContent(question.getContent());
        return questionRepository.save(question);
   }
   public Question getQuestionById(long questionId) {
        return questionRepository.findById(questionId).orElse(null);
   }
}
