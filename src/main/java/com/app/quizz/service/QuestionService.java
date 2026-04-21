package com.app.quizz.service;

import com.app.quizz.dto.QuestionDTO;
import com.app.quizz.model.Question;
import com.app.quizz.repository.QuestionRepository;
import com.app.quizz.repository.UserAnswerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepository repo;

    @Autowired
    private UserAnswerRepository userAnswerRepo;

    // ✅ 1. Add single question
    public Question addQuestion(Question question) {
        return repo.save(question);
    }

    // ✅ 2. Add multiple questions
    public List<Question> addAllQuestions(List<Question> questions) {
        return repo.saveAll(questions);
    }

    // ✅ 3. Get all questions (for testing)
    public List<Question> getAllQuestions() {
        return repo.findAll();
    }

    // ✅ 4. Get random question (no repeat)
    public QuestionDTO getRandomQuestion(Integer sessionId) {

        List<Integer> answeredIds = userAnswerRepo.findAnsweredQuestionIds(sessionId);

        Question question;

        if (answeredIds == null || answeredIds.isEmpty()) {

            List<Question> allQuestions = repo.findAll();

            if (allQuestions.isEmpty()) {
                throw new RuntimeException("No questions available in database");
            }

            int randomIndex = (int) (Math.random() * allQuestions.size());
            question = allQuestions.get(randomIndex);

        } else {

            question = repo.findRandomQuestionExcluding(answeredIds);
        }

        if (question == null) {
            throw new RuntimeException("No more questions available");
        }

        // 🔥 Convert to DTO
        QuestionDTO dto = new QuestionDTO();
        dto.setId(question.getId());
        dto.setQuestionTitle(question.getQuestionTitle());
        dto.setOptionA(question.getOptionA());
        dto.setOptionB(question.getOptionB());
        dto.setOptionC(question.getOptionC());
        dto.setOptionD(question.getOptionD());

        return dto;
        }
}