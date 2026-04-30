package com.telus.quizapp.controller;

import com.telus.quizapp.model.Question;
import com.telus.quizapp.model.QuestionWrapper;
import com.telus.quizapp.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/*now when all this controler for add ,delete ,put ,post is cretaed then i just need to create a
controller for user so user can get the questions accordingly
like https://localhost:8080/quiz/create?category=java&NumQ=5 or difficulty="easy & title=jquiz

so it will direcly show the user detail about this
        */
@RestController
@RequestMapping("/quiz")

public class QuizController {
//https://localhost:8080/quiz/create?category=java & NumQ=5 or difficulty="easy &String title
//requestparam to accept the things from the url we need requestparam to accept category
    //and NumQ as no of question and totle from the url
    @Autowired
    QuizService quizService;
@PostMapping("/create")
    public ResponseEntity<String> createQuiz(@RequestParam String category,@RequestParam int NumQ,@RequestParam String title){

    return quizService.createQuiz(category,NumQ,title);
    //we dont want to return any message here but need to return the quiz here

    }

    //as a normal user if i want to attempt a quiz then i have to fetch the data using the quiz id
    //as soon i give quiz id in the contoller it will give me the questions
    //we will send the https:localhost:8080/quiz/get/id
  //  to get the questions using the id we will send the wquestion id and in the question_question table
    //it will give you the questions
    //http://localhost:8080/quiz/get/2 something just like this
    //as we send this in postmen it will return us the list of questions so reponseEntity<List<Questions>>

    @GetMapping("/get/{id}")
        public ResponseEntity<List<QuestionWrapper>> getQuizQuestion(@PathVariable Integer id){
    //now we cannot direcly send the question to client with option and answers
        /* private String category;
    private String difficulty_level; private String option1;private String option2;private String option3;private String option4;
    private String question_title;
    private String right_Answer;

         */
        //we cannot send all this things to the user basically we need to hide the right answer
        //so we will create using QuestionWrapper
      return quizService.getQuizQuestions(id);
      //so we can pass the all the things like category ,options,right answer, and level of the question
        //but we need the user to only get to know about questions and the option thats why
        //we ware returning a wrapper not the orignal question as lit<QuestiuonWrapper>



        }
        //after all this when someone give a quiz it is the duty of server to  calculate the result
        //and we also want the data or to show coorect result when it submit the form
    //you just need the question ud for the question and the user selected answer
    //so we will  create a new request for submit which the controller calls tghe service and serv ice
  //  will have the parameter like  the question id and the right answerh
    //something like https:localahost:8080/quiz/submit/1
    //suppose user is attempting quiz 1 then and for response we will pass list of responses
    //then each response will have the id so in my case the id is    21`,2,8 that is
    // these id is what we are getting from post,men sending the get request
    // of http://localhost:8080/quiz/get/1
    // {
    //        "id": 21,
    //        "question_title": "What does JVM stand for?",
    //        "option1": "Java Virtual Machine",
    //        "option2": "Just Virtual Memory",
    //        "option3": "JavaScript Virtual Machine",
    //        "option4": "Java Version Manager"
    //    },
    //    {
    //        "id": 2,
    //        "question_title": "What does OOP stand for?",
    //        "option1": "Object-Oriented Programming",
    //        "option2": "Object Ordering Process",
    //        "option3": "Operating Overloaded Pointers",
    //        "option4": "Order of Operations"
    //    },
    //    {
    //        "id": 8,
    //        "question_title": "Which keyword is used to define a variable that won’t be reassigned?",
    //        "option1": "static",
    //        "option2": "final",
    //        "option3": "constant",
    //        "option4": "immutable"
    //    },
    //then for these id we need to fetch answers from the databaseses
    //so in the db we will fetch id want the correct ansers from the database

    //
    //






}
