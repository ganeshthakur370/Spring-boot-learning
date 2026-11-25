package com.aditya.questionservice.controller;

import com.aditya.questionservice.model.question;
import com.aditya.questionservice.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("Questions")
public class questioncontroller {
    @Autowired
    QuestionService questionservice;
    @GetMapping("allQuestions")
    //ResponseEntity is used to check the status and status code
    public ResponseEntity<List<question>> getallquestions(){
        return questionservice.getAllQuestions();}

    @GetMapping("category/{cat}")
    public ResponseEntity<List<question>> getQuestionByCategory(@PathVariable("cat") String category){
        return questionservice.getQuestionByCategory(category);
    }
    @PostMapping("add")
    public ResponseEntity<String> addQuestions(@RequestBody question question){
         return questionservice.addQuestion(question);

    }




    }

