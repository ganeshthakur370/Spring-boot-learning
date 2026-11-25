package com.aditya.questionservice.service;

import com.aditya.questionservice.dao.questiondao;
import com.aditya.questionservice.model.question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class QuestionService {
    @Autowired
    questiondao questiondao;
    //ResponseEntity is used to use the status code
    public ResponseEntity<List<question>> getAllQuestions(){
        try {
            return new ResponseEntity<>(questiondao.findAll(), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
    }


    public ResponseEntity<List<question>> getQuestionByCategory(String category) {
       try {
           return new ResponseEntity<>(questiondao.findAllByCategory(category), HttpStatus.OK);
       } catch (Exception e) {
           e.printStackTrace();

       }
       return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);

    }


    public ResponseEntity<String> addQuestion(question question) {
        questiondao.save(question);
        return new ResponseEntity<>("success",HttpStatus.CREATED);//storing success in response body
    }
}
