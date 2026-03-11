package org.sangam.quora.service;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.sangam.quora.custom_exception.ResourceNotFoundException;
import org.sangam.quora.dto.QuestionCreateRequest;
import org.sangam.quora.dto.QuestionDTO;

import org.sangam.quora.model.Question;
import org.sangam.quora.repository.QuestionRepository;
import org.sangam.quora.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@AllArgsConstructor
public class QuestionServiceImpl implements QuestionService {
    private final ModelMapper modelMapper;
    private final QuestionRepository questionRepository;
    private final UserRepository userRepository;

    @Override
    public String createQuestion(QuestionCreateRequest question) {
//        then find the user
//        User user = userRepository.findById(question.getUserId()).orElseThrow(() -> new ResourceNotFoundException("User not found"));

//
//        Question newQuestion = modelMapper.map(question, Question.class);
//        System.out.println(newQuestion);
////        saved the question
//        newQuestion.setUser(user);
//        questionRepository.save(newQuestion);
        System.out.println(question);
        return "SuccessFully Created Question";
    }

    @Override
    public boolean deleteQuestion(Long id) {
        return false;
    }

    @Override
    public List<QuestionDTO> getAllQuestions() {

        List<QuestionDTO> list = questionRepository.findAll().stream()
                .map(question -> modelMapper.map(question, QuestionDTO.class)).toList();
return list;
    }

    @Override
    public List<QuestionDTO> getAllQuestionsByUserId(Long userId) {
//            here we need to take userId
      return  questionRepository.findAllByUserId(userId).stream().map(q -> modelMapper.map(q,QuestionDTO.class)).toList();
    }

    @Override
    public QuestionDTO getQuestionById(Long id) {

        Question questionNotFound = questionRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Question Not found"));
        return modelMapper.map(questionNotFound, QuestionDTO.class);

    }
}
