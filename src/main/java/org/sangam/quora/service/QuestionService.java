package org.sangam.quora.service;

import org.sangam.quora.dto.QuestionCreateRequest;
import org.sangam.quora.dto.QuestionDTO;
import org.sangam.quora.model.Question;

import java.util.List;

public interface QuestionService {

     String createQuestion(QuestionCreateRequest question);
//    delete the question
     boolean deleteQuestion(Long id);
//     getALlQUestion
    List<QuestionDTO> getAllQuestions();

//    getQuestionof currlogin users
    List<QuestionDTO> getAllQuestionsByUserId(Long userId);

    QuestionDTO getQuestionById(Long id);

    
}
