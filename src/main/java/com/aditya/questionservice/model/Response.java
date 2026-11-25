package com.aditya.questionservice.model;

import lombok.Data;

@Data
public class Response {
    private Integer id;
    private String responses;

    public Response(Integer id, String responses) {
        this.id = id;
        this.responses = responses;
    }

}
