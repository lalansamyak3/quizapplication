package com.telus.quizapp.service;

import com.telus.quizapp.model.Question;
import com.telus.quizapp.dao.QuestionDao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {
@Autowired
QuestionDao questionDao;
//questionservice needs the object of dao or repo here inbuild methods of repo are
    //findall(),saveAll(),deleteall(),deletebyId()etc we dont need to mention tyhis methods directly
    //but if we want more methods we can build it in repo
    //our repo is interface so just name of method no implementration
    //finall() was already in build method of repo but we need to write a method for findbycategory
    //in our repo we need to mention that method for like findBycategory()
    public ResponseEntity<List<Question>> getAllQuestions() {
       //instead of returning a list of it we can also saya a response entity here as above
        //either here or in controller depends on you try and catcah for exception handling
        try {
            return new ResponseEntity<>(questionDao.findAll(), HttpStatus.OK);
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Question>> getQuestionsBYCategory(String category) {



        try {
            return new ResponseEntity<>(questionDao.findByCategory(category),HttpStatus.OK);
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);

    }
//our repo is having in build method save to save the questions
    public ResponseEntity<String> addQuestion(Question question) {
       questionDao.save(question);
       return new ResponseEntity<>("Success",HttpStatus.CREATED);
       //http status 201 is for created means for adding data
    }

    public ResponseEntity<String> deleteQuestion(int id) {
        questionDao.deleteById(id);
        //httpstatus for deleted is 204 data succesfully deleted
        return new ResponseEntity<>("contenet deletd successfully",HttpStatus.NO_CONTENT);

    }
    //IMPORTANT
    //we need status code for the reason that for every request we send from the postmen
    //it will alwyas give you success message no matter what is the request the delete,or put or post request
    //so for every request we send it should show different message
    //like for get it should show 200 means ok
    //for delete it should show 204 successfully deleted
    //for put it should show somediffrent
    //for add or post  it should show 201 for created


    public ResponseEntity<String> updateQuestion(int id, Question question) {

        question.setId(id);   // set path id
        questionDao.save(question);

        return new ResponseEntity<>("Question updated successfully",HttpStatus.OK);
    }
}