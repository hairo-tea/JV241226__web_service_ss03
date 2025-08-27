package ra.session03.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.session03.model.entity.Answer;
import ra.session03.model.entity.Question;
import ra.session03.repository.AnswerRepository;

import java.util.List;

@Service
public class AnswerService {
    @Autowired
    private AnswerRepository answerRepository;

    @Autowired
    private QuestionService questionService;

    public List<Answer> getAllAnswers() {
        return answerRepository.findAll();
    }
    public Answer getAnswerById(long id) {
        return answerRepository.findById(id).orElse(null);
    }
    public Answer saveAnswer(Answer answer, long questionId) {
       Question question = questionService.getQuestionById(questionId) ;
       answer.setQuestion(question);
       answer.setContent(answer.getContent());
       answer.setCorrect(answer.isCorrect());

       return answerRepository.save(answer);
    }
    public List<Answer> getAnswerByQuestionId(long questionId) {
        return answerRepository.findByQuestion_Id(questionId);

    }
}
