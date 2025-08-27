package ra.session03.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ra.session03.model.entity.Exam;
import ra.session03.model.entity.Question;
import ra.session03.service.ExamService;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/exams")
public class ExamController {
    @Autowired
    private ExamService examService;

    @GetMapping
    public String findAll(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "5") int size,
            Model model
    ) {
        Page<Exam> examsPage = examService.getAllExams(PageRequest.of(page, size));
        List<Integer> pages = new ArrayList<>();
        for (int i = 0; i <= examsPage.getTotalPages(); i++) {
            pages.add(i);
        }
        model.addAttribute("exams", examsPage.getContent());
        model.addAttribute("pages", pages);
        model.addAttribute("page", page);
        model.addAttribute("exam", new Exam());
        return "examList";

    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("exam", new Exam());
        return "examForm";
    }

    @PostMapping("/add")
    public String processAddForm(@ModelAttribute("exam") Exam exam) {
        examService.saveExam(exam);
        return "redirect:/exams";

    }

}
