package ra.session03.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ra.session03.model.entity.Exam;
import ra.session03.repository.ExamRepository;

@Service
public class ExamService {
    @Autowired
    private ExamRepository examRepository;
    public Page<Exam> getAllExams(Pageable pageable) {
        return examRepository.findAll(pageable);
    }
    public Exam saveExam(Exam exam) {
        return examRepository.save(exam);
    }
    public Exam getExamById(long  id) {
        return examRepository.findById(id).orElse(null);
    }

}
