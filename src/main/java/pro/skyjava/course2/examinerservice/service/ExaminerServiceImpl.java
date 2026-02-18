package pro.skyjava.course2.examinerservice.service;

import pro.skyjava.course2.examinerservice.domain.Question;
import pro.skyjava.course2.examinerservice.exceptions.NoEnoughQuestionsException;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@pro.skyjava.course2.examinerservice.service.Component
@pro.skyjava.course2.examinerservice.service.Service
public class ExaminerServiceImpl implements ExaminerService {
    private JavaQuestionService services;

    public void ExaminerService(JavaQuestionService service) {
        this.services = service;
    }

    public ExaminerServiceImpl(JavaQuestionService services) {
        this.services = services;
    }

    @Override
    public Collection<Question> getQuestions(int amount) {
        Set<Question> questionsSelected = new HashSet<>();
        if (amount > services.getAll().size()) {
            throw new NoEnoughQuestionsException();
        } else if (amount == services.getAll().size()) {
            return services.getAll().stream().toList();
        }
        while (questionsSelected.size() < amount) {
            questionsSelected.add(services.getRandomQuestion());
        }
        return questionsSelected;
    }
}