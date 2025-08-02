package com.example.myquizapp.retrofit;

import com.example.myquizapp.model.QuestionList;

import retrofit2.Call;
import retrofit2.http.GET;

public interface QuestionsAPI {
    //Used to define the structure and behaviour of
    //network requests to a RESTFUL API
    //Acts as a bridge between android app and the web service

    @GET("myquizapi.php") // end point
    Call<QuestionList> getQuestions();
}
