package com.aditya.questionservice.service;

import com.aditya.questionservice.dao.questiondao;
import com.aditya.questionservice.dao.quizdao;
import com.aditya.questionservice.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
public class quizservice {
    @Autowired
    quizdao quizdao;
    @Autowired
    questiondao questiondao;

    public ResponseEntity<String> createQuiz(String Category , int numQ ,String Title){

        List<question> questions;
        questions = questiondao.findRandomQuestionCategory(Category,numQ);
        quiz quiz=new quiz();
        quiz.setTitle(Title);
        quiz.setQuestions(questions);
        quizdao.save(quiz);
        return new ResponseEntity<>("SUCESS", HttpStatus.CREATED);
    }
    public ResponseEntity<List<questionwrapper>> getQuizQuestions(Integer id){
//Data can be optional so it ensures we get quiz questions or not
        Optional<quiz> quizer = quizdao.findById(id);
        List<question> questionform = quizer.get().getQuestions();//unraps from optional using.get then getting the object
        List<questionwrapper> questionforuser = new ArrayList<>();
        for (question q : questionform){
            questionwrapper qw= new questionwrapper(q.getId(),q.getQuestionTitle(),q.getOption1(),q.getOption2(),q.getOption3(),q.getOption4());
            questionforuser.add(qw);
        }
        return new ResponseEntity<>(questionforuser, HttpStatus.OK);


    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> response) {
        quiz quiz=quizdao.findById(id).get();
        List<question> questions=quiz.getQuestions();
        int right=0;
        int i=0;
        for ( Response responses:response){
            if(responses.getResponses().equals(questions.get(i).getRightAnswer()))
                right++;

            i++;

        }
        return new ResponseEntity<>(right,HttpStatus.OK);

    }
}
