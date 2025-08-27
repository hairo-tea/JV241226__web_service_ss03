package ra.session03.model.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ra.session03.model.entity.Question;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExamSession {
    private long examId;
    private List<Question> questions;
    private int indexQuestion = 0;
    private int trueAnswer = 0;
    private int falseAnswer = 0;

    public ExamSession(long examId, List<Question> questions) {
        this.examId = examId;
        this.questions = questions;
        this.indexQuestion = 0;
        this.trueAnswer = 0;
        this.falseAnswer = 0;
    }

    public Question nextQuestion() {
        if (indexQuestion < questions.size()) {
            return questions.get(indexQuestion++);
        }
        return null;
    }

    public boolean hasNextQuestion() {
        return indexQuestion < questions.size();
    }

    public void increaseTrue() {
        trueAnswer++;
    }

    public void increaseFalse() {
        falseAnswer++;
    }

    public int getTotalQuestion() {
        return questions.size();
    }
}