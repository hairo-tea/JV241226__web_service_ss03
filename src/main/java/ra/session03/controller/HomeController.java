package ra.session03.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ra.session03.model.dto.ExamSession;
import ra.session03.model.entity.Exam;
import ra.session03.model.entity.Question;
import ra.session03.service.AnswerService;
import ra.session03.service.ExamService;
import ra.session03.service.QuestionService;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/home")
public class HomeController {
    @Autowired
    private QuestionService questionService;

    @Autowired
    private AnswerService answerService;

    @Autowired
    private ExamService examService;

    @GetMapping
    public String home(Model model,
                       @RequestParam(name = "page", defaultValue = "0") int page,
                       @RequestParam(name = "size", defaultValue = "5") int size,
                       @RequestParam(name = "search", required = false) String search,
                       HttpSession session) {
        // reset session cũ
        session.removeAttribute("examSession");

        Page<Exam> examPage = examService.getAllExams(PageRequest.of(page, size));
        List<Integer> totalPage = new ArrayList<>();
        for (int i = 1; i <= examPage.getTotalPages(); i++) {
            totalPage.add(i);
        }

        model.addAttribute("search", search);
        model.addAttribute("totalPage", totalPage);
        model.addAttribute("page", examPage);
        model.addAttribute("exams", examPage.getContent());
        return "home";
    }

    @GetMapping("/play/{examId}")
    public String play(@PathVariable long examId, Model model, HttpSession session) {

        ExamSession examSession = (ExamSession) session.getAttribute("examSession");

        if (examSession == null || examSession.getExamId() != examId) {
            List<Question> questions = questionService.getQuestionByExamId(examId);
            if (questions.isEmpty()) {
                model.addAttribute("message", "Bài thi này chưa có câu hỏi !");
                return "home";
            }
            examSession = new ExamSession(examId, questions);
            session.setAttribute("examSession", examSession);
        }

        Question currentQuestion = examSession.nextQuestion();
        model.addAttribute("question", currentQuestion);
        model.addAttribute("examId", examId);
        model.addAttribute("answers", answerService.getAnswerByQuestionId(currentQuestion.getId()));
        return "play";
    }

    @PostMapping("/play/exam/{examId}")
    public String playExam(@PathVariable long examId,
                           @RequestParam("answer") String answer,
                           Model model,
                           HttpSession session) {

        ExamSession examSession = (ExamSession) session.getAttribute("examSession");
        if (examSession == null) {
            return "redirect:/home"; // nếu chưa có session thì quay lại
        }

        if (answer.equals("true")) {
            examSession.increaseTrue();
            model.addAttribute("message", "Bạn đã trả lời đúng !");
        } else {
            examSession.increaseFalse();
            model.addAttribute("message", "Bạn đã trả lời sai !");
        }

        if (!examSession.hasNextQuestion()) {
            model.addAttribute("trueAnswer", examSession.getTrueAnswer());
            model.addAttribute("falseAnswer", examSession.getFalseAnswer());
            model.addAttribute("totalQuestion", examSession.getTotalQuestion());

            // clear session khi thi xong
            session.removeAttribute("examSession");
            return "result";
        }

        Question nextQuestion = examSession.nextQuestion();
        model.addAttribute("question", nextQuestion);
        model.addAttribute("examId", examId);
        model.addAttribute("answers", answerService.getAnswerByQuestionId(nextQuestion.getId()));
        return "play";
    }
}
