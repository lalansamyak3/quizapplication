package com.telus.quizapp.dao;

import com.telus.quizapp.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizDao extends JpaRepository<Quiz,Integer> {
    //quiz dao is similiar like the userrepo interface thats extends jparepository we can also use the crud repo
    //but the crud repository is the like jpa but some specicial features
    //jpa repo take two parameter (table name(Quiz) and primary key that is (Integer))
    //so we also need to create quiz table in databases and also create model of quiz



}
