package com.aditya.questionservice.dao;

import com.aditya.questionservice.model.quiz;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface quizdao extends JpaRepository<quiz,Integer> {


}
