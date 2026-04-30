package com.telus.quizapp.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;
@Entity
@Data
//using @Data for lombok to reduce boiler plate code to create getter and setter
public class Quiz {
    //for every quiz we basically need 3 things only
    //primary key ,title,questions only these things are needed
    //based on the title we can get to know the type of quiz and its questions
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String title;
    //one quiz can have multiple questions so we have list<questions>
    //here we will do many to many mapping so for many to many mapping
    //quiz class will have multiple questions as list<questions>
    //and question class will have list of quiz as list<Quiz> then
    //create a quiz then use list of quiz as list<questions> sc
    //sc.add(q1),sc.add(q2),sc.add(q3)
    //similarly for question create List<Quiz> ab
    //ab.add(quiz1),ab.add(quiz2) etc
    @ManyToMany
    private List<Question> questions;
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    // ===== Getter & Setter for questions =====
    public List<Question> getQuestions() {
        return questions;
    }

    public void setQuestions(List<Question> questions) {
        this.questions = questions;
    }


}
