package com.aditya.questionservice.dao;

import com.aditya.questionservice.model.question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface questiondao extends JpaRepository<question,Integer> {

    @Query(value = " SELECT * FROM question q WHERE q.category=:category ORDER BY RANDOM() LIMIT :numQ",nativeQuery = true)
    List<question> findRandomQuestionCategory(String category, int numQ);


    //Jpa gives data because column name is same as category
    List<question> findAllByCategory(String category);
}
