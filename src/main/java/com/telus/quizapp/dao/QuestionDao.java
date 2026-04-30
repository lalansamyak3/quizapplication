package com.telus.quizapp.dao;

import com.telus.quizapp.model.Question;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

//repo is used to communicate to our db we can implement or just name more methods herelike the
// list<user> findbynameorage or use jpql if you are poor in forming methods used of jpql
//create a method and above it use
@Repository
public interface QuestionDao  extends JpaRepository<Question,Integer> {

  List<Question> findByCategory(String category);
  //either we can use jpql or use the native query using @Query annotation
  @Query(value = "SELECT * FROM question q WHERE q.category = :category ORDER BY RAND() LIMIT :numQ", nativeQuery = true)
  List<Question> findRandomQuestionsByCategory(@Param("category") String category,
                                               @Param("numQ") int numQ);
}


/*1️⃣ Controller → use @RequestParam

Used to read data from the URL.

Example URL:

http://localhost:8080/quiz/create?category=java&NumQ=10&title=JQUIZ

Controller:

@PostMapping("/create")
public ResponseEntity<String> createQuiz(
        @RequestParam String category,
        @RequestParam int NumQ,
        @RequestParam String title) {

    return quizService.createQuiz(category, NumQ, title);
}

Here:

URL Parameter	Annotation
category	@RequestParam
NumQ	@RequestParam
title	@RequestParam

Because they come from the URL.

2️⃣ Service → normal Java method call

Service just receives the values.

public ResponseEntity<String> createQuiz(String category, int numQ, String title)

No annotation needed here.

3️⃣ Repository → use @Param

Now when you write a custom SQL query, Spring needs to map query variables.

Repository:

@Query(value = "SELECT * FROM question q WHERE q.category=:category ORDER BY RAND() LIMIT :numQ", nativeQuery = true)
List<Question> findRandomQuestionsByCategory(
        @Param("category") String category,
        @Param("numQ") int numQ);

Here:

Query Variable	Annotation
:category	@Param("category")
:numQ	@Param("numQ")
📌 Flow of data
URL
 ↓
Controller  (@RequestParam)
 ↓
Service     (normal parameters)
 ↓
Repository  (@Param)
 ↓
Database

Example flow:

URL:
category=java&NumQ=10

Controller:
@RequestParam String category
@RequestParam int NumQ

Service:
createQuiz(category,NumQ,title)

Repository:
@Param("category")
@Param("numQ")
✅ Final answer to your question

Yes ✔

URL → Controller → @RequestParam

Repository Query → Database → @Param

 */
