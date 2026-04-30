package com.telus.quizapp.controller;


import com.telus.quizapp.model.Question;

import com.telus.quizapp.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {
    //autowired take the object of service class then call the method of service class that is
    //getAllQuestions() using its object it will return list of question to controller
    //whener we call localhost8080/question/allquestion will give list of questions to you
    @Autowired
       QuestionService questionService;
    @GetMapping("/allQuestions")
    public ResponseEntity<List<Question>> getAllQuestions() {
        //we can directly pass return questionService.getAllQuestion() and use method return type as 
        //List<questions> 
        // but we also want to return status not only the questions so we need return type as
        //reponseEntity<Question> 
        //code for this it take 2 parameter one as the all question to be returned and another the status
        //status like 200,201,404,405,500 etc
        //either use reponseentity direcltly here in controller or use it in sservice class your choice
        return questionService.getAllQuestions();
    }
    //now if we want to fetch not all question but based on a category use it
    //local host 8080/question/category/java
    //or
    //local host 8080/question/catehgory/pyth
    //for certain tuype that whenever we pass the url in browser so pathvarivale binds the temple varivbale
    //to method paframeter of controller

    @GetMapping("category/{category}")
    public ResponseEntity<List<Question>> getQuestionByCategory(@PathVariable String category){
        //we can directly return questioonservice.getQuestionsBycateggory(category)
        //but we will use response entity which take two parameter such as the 
        //1)the questionService.getQuestionByCategerory() and the second one is 
        //2)the http response like 200 for sucess 201 for created 202 for accepted 
        //500 server erors,404 for server not found and 405 wrong kmethod used 
        
return questionService.getQuestionsBYCategory(category);
    }


    //now we want to add question so we need to create a controller which
    //will have have list which will take all the things like the category question ,id ,and all other detail then
    //this will be oprovided to our service class
    //Question question means this method takes the things wgich are ther in our question like the id
    //name,age etc
    //firslty we have taken data from server to client
    //but in add question we want to send data from client to server so format should be in json
    //as the server also have each question like this
    /*  {
    "category": "java",
    "difficulty_level": "Easy",
    "id": 1,
    "option1": "A function",
    "option2": "An object",
    "option3": "A data structure",
    "option4": "A loop",
    "question_title": "What is a class in Java?",
    "right_Answer": "An object"
  },
  */

//for adding or dleeting we need requestbody as it take the questions in form of object
    //this controller for adding question

    @PostMapping("/add")
    public ResponseEntity<String> addQuestion(@RequestBody Question question){
        //we can also return string here but we also want to return string with a message
        //thats why return type here as repsonseentity<String>
        //and in service method for this we will return reponseentity<>(string,http statuscode)
    return questionService.addQuestion(question);

    }
    //so for sending data we either need to create a form to dsend the data or we can use postmen so send
    //as poistmen we send using post and in body we pass the json


    //now to delete a question of particular tyepe we need deletemapping
    //delete mapping delete  a question of particular type
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteQuestion(@PathVariable int id) {

        return questionService.deleteQuestion(id);

    }
    //post is used to send a whole json data but put is used to update a data we already have
    //firstly using the url tell the question you need to update using its id as well
    //like localhost 8080/questions/update/3
    //then using the body send the question only
    //in case of post we use localhost 8080/add/id
    //and for body we add the
    @PutMapping("/update/{id}")
    public ResponseEntity<String>updateQuestion(@PathVariable int id,
                                 @RequestBody Question question) {

        return questionService.updateQuestion(id, question);
    }
   /* ow when all this controler for add ,delete ,put ,post is cretaed then i just need to create a
    controller for user so user can get the questions accordingly
    like https://localhost:8080/quiz/create?category=java&no of question=5 or difficulty="easy & title=jquiz
    so it will direcly show the user detail about this
            */

}