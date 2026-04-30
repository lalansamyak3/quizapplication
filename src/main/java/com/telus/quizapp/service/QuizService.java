package com.telus.quizapp.service;

import com.telus.quizapp.dao.QuestionDao;
import com.telus.quizapp.dao.QuizDao;
import com.telus.quizapp.model.Question;
import com.telus.quizapp.model.QuestionWrapper;
import com.telus.quizapp.model.Quiz;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {
   //2 different quiz can have the same question thats why we will use many to many
    //many quiz is having many questions
    @Autowired
   QuizDao quizDao;
    @Autowired
    QuestionDao questiondao;

    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
        List<Question> question = questiondao.findRandomQuestionsByCategory(category,numQ);

        //questiondao is not having these method so we need to create this method for our dao as well
        //question responsiblity is questiondao not the quiz dao
        Quiz quiz = new Quiz();
         quiz.setTitle(title);
         quiz.setQuestions(question);
         quizDao.save(quiz);
         return new ResponseEntity<>("success", HttpStatus.CREATED);





    }

//as we know we are returning Ouestionwrapper due to reason that the client or user
    //should know only the question and option not the difficulty level and not the the right answer there

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
     // Quiz quiz=quizDao.findById(id);
      //but we will use optional as if id wont exist nornalllty irt will throw eror
        Optional<Quiz> quiz=quizDao.findById(id);
        List<Question> questionFromDb=quiz.get().getQuestions();
        //we get the questions not the questionWrapper so we need to ,anually convert question
        //to the question wrapper
        List<QuestionWrapper> questionForUSer=new ArrayList<>();


        for(Question q : questionFromDb){

            QuestionWrapper qw = new QuestionWrapper(
                    q.getId(),
                    q.getQuestion_title(),
                    q.getOption1(),
                    q.getOption2(),
                    q.getOption3(),
                    q.getOption4()
            );

            questionForUSer.add(qw);
        }

        return new ResponseEntity<>(questionForUSer,HttpStatus.OK);

    }
}
