package ra.session03.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ra.session03.model.entity.Answer;
import ra.session03.model.entity.Question;
import ra.session03.service.AnswerService;
import ra.session03.service.QuestionService;



@Controller
@RequestMapping("/answers")
public class AnswerController {
    @Autowired
    private AnswerService answerService;

    @Autowired
    private QuestionService questionService;

    @GetMapping("/questions/{id}")
    public String getAnswers(@PathVariable long  id, Model model) {
        Question question = questionService.getQuestionById(id);

        model.addAttribute("answers", answerService.getAnswerByQuestionId(id));
        model.addAttribute("answer", new Answer());
        model.addAttribute("question", question);
        model.addAttribute("questionId", id);

        return "questionDetail";
    }

    @PostMapping("/question/{id}/add")
    public String addAnswer(@PathVariable long  id, Model model,
                            @ModelAttribute("answer") Answer answer) {

        model.addAttribute("questionId", id);
        answerService.saveAnswer(answer, id);
        return "redirect:/answers/questions/" + id;
    }

}
