package ra.session03.controller;

import org.apache.catalina.LifecycleState;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ra.session03.model.entity.Exam;
import ra.session03.model.entity.Question;
import ra.session03.service.ExamService;
import ra.session03.service.QuestionService;

import java.util.List;

@Controller
@RequestMapping("/questions")
public class QuestionController {
    @Autowired
    private QuestionService questionService;

    @Autowired
    private ExamService examService;

    //hiển thị danh sách các câu hỏi
    // của bài thi theo id bài thi gửi lên .
    @GetMapping("/exam/{id}")
    public String showExamQuestions(@PathVariable long id, Model model) {
        Exam exam = examService.getExamById(id);
        List<Question> questions = questionService.getQuestionByExamId(id);
        model.addAttribute("exam", exam);
        model.addAttribute("questions", questions);
        model.addAttribute("examId", id);
        return "questionList";
    }

    //+ GET /questions/exam/{id}/add : hiển thị form thêm mới câu hỏi .
    @GetMapping("/exam/{id}/add")
    public String showAddQuestionForm(@PathVariable long id,
                                      @ModelAttribute("question") Question question,
                                      Model model) {
        Exam exam = examService.getExamById(id);
        model.addAttribute("exam", exam);
        model.addAttribute("question", new Question());
        return "addQuestion";
    }

    //+ POST   /questions/exam/{id}/add : Xử lý tạo mới câu hỏi cho bài thi
    @PostMapping("/exam/{id}/add")
    public String addQuestion(@ModelAttribute Question question, @PathVariable long id, Model model) {

        questionService.saveQuestion(question, id);
        return "redirect:/questions/exam/" + id;

    }
}
