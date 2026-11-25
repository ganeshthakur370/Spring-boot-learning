package com.aditya.questionservice.controller;


import com.aditya.questionservice.model.Response;
import com.aditya.questionservice.model.questionwrapper;
import com.aditya.questionservice.service.quizservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class quizcontroller {
    @Autowired
    quizservice quizservice;
    @PostMapping("create")
    //create?category= &numQ= &Title=  runs for this url
    public ResponseEntity<String> createQuiz(@RequestParam String category , @RequestParam int numQ,@RequestParam String title ){
        return quizservice.createQuiz(category,numQ,title);
    }
    @GetMapping("get/{id}")
    public ResponseEntity<List<questionwrapper>> getQuizQuestion(@PathVariable Integer id){
        return quizservice.getQuizQuestions(id);
    }
    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable Integer id, @RequestBody List<Response> response){
        return quizservice.calculateResult(id,response);



    }

}
